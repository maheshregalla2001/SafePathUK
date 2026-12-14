package uk.ac.tees.mad.s3654526.ui.areadetail

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import uk.ac.tees.mad.s3654526.R
import uk.ac.tees.mad.s3654526.SafePathApp
import uk.ac.tees.mad.s3654526.data.CachedCrime
import uk.ac.tees.mad.s3654526.data.Crime
import uk.ac.tees.mad.s3654526.data.CrimeApi
import uk.ac.tees.mad.s3654526.data.cleanPostcode
import uk.ac.tees.mad.s3654526.data.isPostcode
import java.io.IOException

data class AreaState(
    val loading: Boolean = false,
    val postcode: String = "",
    val crimes: List<CachedCrime> = emptyList(),
    val offline: Boolean = false,
    val message: Int? = null
)

class AreaViewModel(app: Application) : AndroidViewModel(app) {

    private val db = (app as SafePathApp).db
    private val dao = db.crimes()

    private val _state = MutableStateFlow(AreaState())
    val state = _state.asStateFlow()

    fun search(typed: String) {
        val code = cleanPostcode(typed)
        if (!isPostcode(code)) {
            _state.value = AreaState(message = R.string.area_bad_format)
            return
        }
        viewModelScope.launch {
            show(key = code, name = code) {
                val place = CrimeApi.api.postcode(code).result
                CrimeApi.api.crimes(place.latitude, place.longitude)
            }
        }
    }

    fun openPlace(id: Long) {
        viewModelScope.launch {
            val place = db.places().byId(id) ?: return@launch
            show(key = "place-$id", name = place.name) {
                CrimeApi.api.crimes(place.lat, place.lng)
            }
        }
    }

    private suspend fun show(key: String, name: String, fetch: suspend () -> List<Crime>) {
        _state.value = AreaState(loading = true)
        try {
            val crimes = fetch().map {
                CachedCrime(
                    postcode = key,
                    category = it.category,
                    street = it.location.street.name,
                    month = it.month
                )
            }
            dao.deleteFor(key)
            dao.addAll(crimes)
            _state.value = AreaState(
                postcode = name,
                crimes = crimes,
                message = if (crimes.isEmpty()) R.string.area_none else null
            )
        } catch (e: HttpException) {
            val text = if (e.code() == 404) R.string.area_bad_postcode else R.string.area_failed
            _state.value = AreaState(message = text)
        } catch (e: IOException) {
            val saved = dao.forPostcode(key)
            _state.value = if (saved.isEmpty()) {
                AreaState(message = R.string.area_no_internet)
            } else {
                AreaState(postcode = name, crimes = saved, offline = true)
            }
        }
    }
}
