package uk.ac.tees.mad.sxxxxxxxx.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

data class Crime(val category: String, val month: String, val location: CrimeLocation)
data class CrimeLocation(val street: Street)
data class Street(val name: String)

data class PostcodeReply(val result: PostcodeResult)
data class PostcodeResult(val latitude: Double, val longitude: Double)

interface CrimeApi {

    @GET("https://api.postcodes.io/postcodes/{code}")
    suspend fun postcode(@Path("code") code: String): PostcodeReply

    @GET("crimes-street/all-crime")
    suspend fun crimes(@Query("lat") lat: Double, @Query("lng") lng: Double): List<Crime>

    companion object {
        val api: CrimeApi by lazy {
            Retrofit.Builder()
                .baseUrl("https://data.police.uk/api/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(CrimeApi::class.java)
        }
    }
}
