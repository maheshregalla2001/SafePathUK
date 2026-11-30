package uk.ac.tees.mad.sxxxxxxxx.ui.saved

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import uk.ac.tees.mad.sxxxxxxxx.SafePathApp
import uk.ac.tees.mad.sxxxxxxxx.data.Place

class SavedPlacesViewModel(app: Application) : AndroidViewModel(app) {

    private val dao = (app as SafePathApp).db.places()

    val places = dao.all().stateIn(
        viewModelScope,
        SharingStarted.Lazily,
        emptyList()
    )

    fun add(name: String, lat: Double, lng: Double) {
        viewModelScope.launch {
            dao.add(Place(name = name, lat = lat, lng = lng))
        }
    }

    fun remove(id: Long) {
        viewModelScope.launch { dao.delete(id) }
    }
}
