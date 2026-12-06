package uk.ac.tees.mad.sxxxxxxxx.ui.areadetail

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import uk.ac.tees.mad.sxxxxxxxx.R
import uk.ac.tees.mad.sxxxxxxxx.SafePathApp
import uk.ac.tees.mad.sxxxxxxxx.data.CachedCrime
import uk.ac.tees.mad.sxxxxxxxx.data.CrimeApi
import java.io.IOException

data class AreaState(
    val loading: Boolean = false,
    val postcode: String = "",
    val crimes: List<CachedCrime> = emptyList(),
    val offline: Boolean = false,
    val message: Int? = null
)

class AreaViewModel(app: Application) : AndroidViewModel(app) {

    private val dao = (app as SafePathApp).db.crimes()

    private val _state = MutableStateFlow(AreaState())
    val state = _state.asStateFlow()

    fun search(typed: String) {
        val code = typed.uppercase().replace(" ", "")
        if (code.isEmpty()) return

        _state.value = AreaState(loading = true)
        viewModelScope.launch {
            try {
                val place = CrimeApi.api.postcode(code).result
                val crimes = CrimeApi.api.crimes(place.latitude, place.longitude).map {
                    CachedCrime(
                        postcode = code,
                        category = it.category,
                        street = it.location.street.name,
                        month = it.month
                    )
                }
                dao.deleteFor(code)
                dao.addAll(crimes)
                _state.value = AreaState(
                    postcode = code,
                    crimes = crimes,
                    message = if (crimes.isEmpty()) R.string.area_none else null
                )
            } catch (e: HttpException) {
                val text = if (e.code() == 404) R.string.area_bad_postcode else R.string.area_failed
                _state.value = AreaState(message = text)
            } catch (e: IOException) {
                val saved = dao.forPostcode(code)
                _state.value = if (saved.isEmpty()) {
                    AreaState(message = R.string.area_no_internet)
                } else {
                    AreaState(postcode = code, crimes = saved, offline = true)
                }
            }
        }
    }
}
