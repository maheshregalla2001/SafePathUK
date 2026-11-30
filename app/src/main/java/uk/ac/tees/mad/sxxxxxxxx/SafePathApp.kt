package uk.ac.tees.mad.sxxxxxxxx

import android.app.Application
import uk.ac.tees.mad.sxxxxxxxx.data.AppDb

class SafePathApp : Application() {
    val db by lazy { AppDb.get(this) }
}
