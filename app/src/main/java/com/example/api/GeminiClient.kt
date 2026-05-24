package com.example.api

import android.util.Log
import com.example.BuildConfig
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

@JsonClass(generateAdapter = true)
data class Part(
    @Json(name = "text") val text: String? = null
)

@JsonClass(generateAdapter = true)
data class Content(
    @Json(name = "parts") val parts: List<Part>
)

@JsonClass(generateAdapter = true)
data class GenerateContentRequest(
    @Json(name = "contents") val contents: List<Content>,
    @Json(name = "systemInstruction") val systemInstruction: Content? = null
)

@JsonClass(generateAdapter = true)
data class Candidate(
    @Json(name = "content") val content: Content? = null
)

@JsonClass(generateAdapter = true)
data class GenerateContentResponse(
    @Json(name = "candidates") val candidates: List<Candidate>? = null
)

interface GeminiApiService {
    @POST("v1beta/models/gemini-3.5-flash:generateContent")
    suspend fun generateContent(
        @Query("key") apiKey: String,
        @Body request: GenerateContentRequest
    ): GenerateContentResponse
}

object GeminiClient {
    private const val TAG = "GeminiClient"
    private const val BASE_URL = "https://generativelanguage.googleapis.com/"

    // Safely retrieve the key from BuildConfig
    val apiKey: String = BuildConfig.GEMINI_API_KEY

    val isKeyConfigured: Boolean
        get() = apiKey.isNotEmpty() && apiKey != "MY_GEMINI_API_KEY"

    private val moshi: Moshi by lazy {
        Moshi.Builder()
            .addLast(KotlinJsonAdapterFactory())
            .build()
    }

    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
            .build()
    }

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
    }

    val service: GeminiApiService by lazy {
        retrofit.create(GeminiApiService::class.java)
    }

    suspend fun askAssistant(prompt: String): String {
        if (!isKeyConfigured) {
            Log.w(TAG, "API Key is not configured or still placeholder.")
            return getFallbackResponse(prompt)
        }

        val request = GenerateContentRequest(
            contents = listOf(Content(parts = listOf(Part(text = prompt)))),
            systemInstruction = Content(
                parts = listOf(
                    Part(
                        text = "Anda adalah Asisten Virtual (AI Assistant) resmi dari Kantor Urusan Agama (KUA) " +
                                "Kecamatan Kedondong, Kabupaten Pesawaran, Lampung. Layani pengguna dengan ramah, " +
                                "sopan, islami, dan sampaikan informasi mengenai pelayanan nikah online, jadwal penghulu, " +
                                "bimbingan perkawinan (BINWIN), pengaduan masyarakat, serta wakaf & zakat. " +
                                "Gunakan bahasa Indonesia yang baik dan bantu pengecekan berkas administrasi secara informatif."
                    )
                )
            )
        )

        return try {
            val response = service.generateContent(apiKey, request)
            response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                ?: "Maaf, tidak dapat menghasilkan jawaban saat ini."
        } catch (e: Exception) {
            Log.e(TAG, "Failed calling Gemini API", e)
            "Koneksi terganggu: ${e.localizedMessage}. Menyalakan jawaban cadangan KUA Kedondong...\n\n" + getFallbackResponse(prompt)
        }
    }

    private fun getFallbackResponse(prompt: String): String {
        val query = prompt.lowercase()
        return when {
            query.contains("nikah") || query.contains("daftar") -> {
                "🏠 **Alur Pendaftaran Nikah Online KUA Kedondong**:\n" +
                        "1. Lengkapi berkas dari Desa (N1-N4).\n" +
                        "2. Isi formulir pendaftaran di menu **Pendaftaran Nikah** pada aplikasi SIKUA.\n" +
                        "3. Unggah pas foto ukuran 2x3 & 4x6 latar biru, scan KTP, KK, & N1-N4.\n" +
                        "4. Operator akan memeriksa berkas Anda (Status: Validasi Berkas).\n" +
                        "5. Datang ke KUA membawa berkas fisik asli paling lambat 10 hari kerja sebelum pernikahan untuk verifikasi akhir."
            }
            query.contains("biaya") -> {
                "💵 **Informasi Biaya Nikah**:\n" +
                        "- **Rp 0,- (GRATIS)** jika proses akad dilaksanakan di **Kantor KUA Kecamatan Kedondong** pada hari dan jam kerja (Senin - Jumat, 08:00 - 16:00).\n" +
                        "- **Rp 600.000,-** disetor langsung ke kas negara via Bank persepsi/Kantor Pos, jika akad dilaksanakan di **Luar Kantor KUA** (kediaman/masjid) atau di luar jam kerja."
            }
            query.contains("syarat") || query.contains("berkas") -> {
                "📄 **Persyaratan Administrasi Nikah**:\n" +
                        "- Surat pengantar kelurahan/desa (Model N1).\n" +
                        "- Surat persetujuan mempelai (Model N2).\n" +
                        "- Surat izin orang tua bagi catin di bawah 21 tahun (Model N3).\n" +
                        "- Pas foto 2x3 latar biru (4 lembar) & 4x6 (2 lembar).\n" +
                        "- Fotokopi KTP, Kartu Keluarga, Akta Kelahiran catin & orang tua.\n" +
                        "- Surat rekomendasi nikah dari KUA asal jika menumpang nikah."
            }
            query.contains("binwin") || query.contains("bimbingan") -> {
                "📝 **Bimbingan Perkawinan (BINWIN)**:\n" +
                        "BINWIN sangat wajib diikuti oleh calon pengantin untuk membekali fondasi keluarga sakinah. " +
                        "Pendaftaran dilakukan secara online. Selesai bimbingan, peserta berhak mendapatkan " +
                        "**Sertifikat BINWIN Digital** otomatis yang tersimpan aman di aplikasi."
            }
            query.contains("wakaf") || query.contains("zakat") -> {
                "🕌 **Pelayanan Wakaf & Zakat KUA Kedondong**:\n" +
                        "- Kami melayani pendaftaran ikrar wakaf tanah, verifikasi berkas tanah wakaf, serta penerbitan Akta Ikrar Wakaf (AIW).\n" +
                        "- Kami bekerja sama dengan LazisNU & LazisMU Pesawaran serta BAZNAS untuk rekap donasi zakat maal/fitrah bagi kesejahteraan umat."
            }
            else -> {
                "Assalamu'alaikum! Selamat datang di Layanan Asisten Pintar KUA Kedondong. " +
                        "Saya bisa membimbing Anda tentang:\n" +
                        "- Keperluan pendaftaran nikah dan biayanya\n" +
                        "- Syarat akta rekomendasi nikah\n" +
                        "- Kelengkapan berkas N1-N4\n" +
                        "- Pelaksanaan Bimbingan Perkawinan (BINWIN)\n" +
                        "- Penugasan jadwal penghulu KUA Pesawaran\n\n" +
                        "Silakan sampaikan pertanyaan spesifik Anda!"
            }
        }
    }
}
