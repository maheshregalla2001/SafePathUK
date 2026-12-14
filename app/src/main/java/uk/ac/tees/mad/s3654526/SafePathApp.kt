package uk.ac.tees.mad.s3654526

import android.app.Application
import uk.ac.tees.mad.s3654526.data.AppDb

class SafePathApp : Application() {
    val db by lazy { AppDb.get(this) }
}
