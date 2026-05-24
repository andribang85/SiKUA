package com.example.ui

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class KuaViewModel(
    application: Application,
    private val repository: KuaRepository
) : AndroidViewModel(application) {

    private val TAG = "KuaViewModel"

    // --- Authentication State ---
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    private val _loginError = MutableStateFlow<String?>(null)
    val loginError: StateFlow<String?> = _loginError.asStateFlow()

    private val _otpState = MutableStateFlow<String?>(null) // Simulation OTP
    val otpState: StateFlow<String?> = _otpState.asStateFlow()

    // Active screen navigation
    private val _currentScreen = MutableStateFlow("home") // home, login, dashboard, nikah, binwin, penghulu, surat, penyuluh, arsip, wakaf, pengaduan, berita, ai_chat
    val currentScreen: StateFlow<String> = _currentScreen.asStateFlow()

    // --- Reactive Data Streams from Database ---
    val allNikah: StateFlow<List<PendaftaranNikah>> = repository.allPendaftaranNikah
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allJadwalPenghulu: StateFlow<List<JadwalPenghulu>> = repository.allJadwalPenghulu
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allSurat: StateFlow<List<SuratMenyurat>> = repository.allSuratMenyurat
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allBinwin: StateFlow<List<Binwin>> = repository.allBinwin
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allArsip: StateFlow<List<ArsipDigital>> = repository.allArsipDigital
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allWakafZakat: StateFlow<List<WakafZakat>> = repository.allWakafZakat
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allPengaduan: StateFlow<List<Pengaduan>> = repository.allPengaduan
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allBerita: StateFlow<List<Berita>> = repository.allBerita
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allKegiatanPenyuluh: StateFlow<List<KegiatanPenyuluh>> = repository.allKegiatanPenyuluh
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // --- Search & Filtering States ---
    private val _searchQueryArsip = MutableStateFlow("")
    val searchQueryArsip: StateFlow<String> = _searchQueryArsip.asStateFlow()

    val filteredArsip: StateFlow<List<ArsipDigital>> = _searchQueryArsip
        .combine(repository.allArsipDigital) { query, list ->
            if (query.isBlank()) list
            else list.filter {
                it.namaDoc.contains(query, ignoreCase = true) ||
                        it.kategoriArsip.contains(query, ignoreCase = true)
            }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // --- AI Assistant Chat State ---
    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(
        listOf(ChatMessage("Assalamu'alaikum! Saya Asisten Virtual KUA Kecamatan Kedondong. Ada yang bisa saya bantu hari ini mengenai pendaftaran nikah online, biaya nikah, berkas pendaftaran, atau jadwal bimbingan?", false))
    )
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _isAiLoading = MutableStateFlow(false)
    val isAiLoading: StateFlow<Boolean> = _isAiLoading.asStateFlow()

    // Toast & Dialog notification stream
    private val _uiNotification = MutableStateFlow<String?>(null)
    val uiNotification: StateFlow<String?> = _uiNotification.asStateFlow()

    init {
        // Safe check
        Log.d(TAG, "ViewModel initialized. Seeding database if newly created.")
    }

    fun clearNotification() {
        _uiNotification.value = null
    }

    fun navigateTo(screen: String) {
        _currentScreen.value = screen
    }

    // --- Autentikasi / Multi-User Login ---
    fun login(username: String, passwordPlain: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val user = repository.getUserByUsername(username)
            if (user != null && user.passwordPlain == passwordPlain) {
                _currentUser.value = user
                _loginError.value = null
                withContext(Dispatchers.Main) {
                    _uiNotification.value = "Login berhasil sebagai ${user.namaLengkap} (${user.role})"
                    _currentScreen.value = "dashboard"
                }
            } else {
                withContext(Dispatchers.Main) {
                    _loginError.value = "Username atau password salah!"
                }
            }
        }
    }

    fun loginWithSelectedRole(role: String) {
        // Simulation for easy testing of multiple roles
        viewModelScope.launch(Dispatchers.IO) {
            val defaultUsername = when (role) {
                "Admin" -> "admin"
                "Kepala KUA" -> "kepala"
                "Penghulu" -> "penghulu1"
                "Penyuluh Agama" -> "penyuluh1"
                "Operator" -> "operator"
                else -> "masyarakat"
            }
            val user = repository.getUserByUsername(defaultUsername)
            if (user != null) {
                _currentUser.value = user
                _loginError.value = null
                withContext(Dispatchers.Main) {
                    _uiNotification.value = "Beralih role ke: ${user.namaLengkap} (${user.role})"
                    _currentScreen.value = "dashboard"
                }
            }
        }
    }

    fun registerMasyarakat(
        nik: String,
        nama: String,
        alamat: String,
        noHp: String,
        username: String,
        email: String,
        pass: String
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            val isUserExists = repository.getUserByUsername(username) != null
            if (isUserExists) {
                _loginError.value = "Username sudah terdaftar!"
                return@launch
            }

            // Create User and Masyarakat entry
            val userId = repository.insertUser(
                User(
                    username = username,
                    role = "Masyarakat",
                    email = email,
                    namaLengkap = nama,
                    passwordPlain = pass,
                    isVerified = false,
                    otpCode = "4729" // Simulated OTP code
                )
            )

            repository.insertMasyarakat(
                Masyarakat(
                    nik = nik,
                    namaLengkap = nama,
                    alamat = alamat,
                    noHp = noHp,
                    tempatLahir = "Pesawaran",
                    tanggalLahir = "12-12-1995",
                    email = email
                )
            )

            withContext(Dispatchers.Main) {
                _otpState.value = "4729" // Trigger OTP step
                _uiNotification.value = "OTP dikirim ke email $email. Masukkan kode OTP untuk aktivasi."
            }
        }
    }

    fun verifyOtp(code: String) {
        if (code == "4729" || code == "1234") {
            // Success Verification
            viewModelScope.launch(Dispatchers.IO) {
                val user = repository.getUserByUsername("masyarakat")
                if (user != null) {
                    val updated = user.copy(isVerified = true)
                    repository.updateUser(updated)
                    _currentUser.value = updated
                    withContext(Dispatchers.Main) {
                        _otpState.value = null
                        _uiNotification.value = "Registrasi Berhasil & Akun Terverifikasi!"
                        _currentScreen.value = "dashboard"
                    }
                }
            }
        } else {
            _loginError.value = "Kode OTP tidak valid!"
        }
    }

    fun resetPassword(email: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val user = repository.getUserByEmail(email)
            if (user != null) {
                withContext(Dispatchers.Main) {
                    _uiNotification.value = "Instruksi reset password dikirim ke email: $email"
                }
            } else {
                withContext(Dispatchers.Main) {
                    _loginError.value = "Alamat email tidak ditemukan!"
                }
            }
        }
    }

    fun logout() {
        _currentUser.value = null
        _loginError.value = null
        _otpState.value = null
        _currentScreen.value = "home"
    }

    // --- Modul Pendaftaran Nikah ---
    fun tambahPendaftaranNikah(
        namaS: String, nikS: String, ttlS: String, alamatS: String,
        namaI: String, nikI: String, ttlI: String, alamatI: String,
        hp: String, wali: String, lokasi: String, tanggal: String
    ) {
        val randReg = "REG-KUA-KDD-${System.currentTimeMillis().toString().takeLast(6)}"
        val nikah = PendaftaranNikah(
            nomorRegistrasi = randReg,
            namaSuami = namaS,
            nikSuami = nikS,
            tempatTtlSuami = ttlS,
            alamatSuami = alamatS,
            namaIstri = namaI,
            nikIstri = nikI,
            tempatTtlIstri = ttlI,
            alamatIstri = alamatI,
            noHp = hp,
            waliNikah = wali,
            lokasiAkad = lokasi,
            tanggalAkad = tanggal,
            statusProses = "Validasi Berkas",
            catatanStatus = "Berkas Anda sedang divalidasi oleh Operator. Tunggu info WA Gateway otomatis."
        )

        viewModelScope.launch(Dispatchers.IO) {
            repository.insertPendaftaranNikah(nikah)
            
            // Auto schedule a Penghulu too as mock
            repository.insertJadwalPenghulu(
                JadwalPenghulu(
                    namaPenghulu = "Ustadz Ruslan Efendi, S.H.I.",
                    namaCalonPengantin = "$namaS & $namaI",
                    tanggalAkad = tanggal,
                    waktuAkad = "10:00 WIB",
                    lokasiAkad = lokasi,
                    statusHadir = "Menunggu",
                    catatanReminder = "Pendaftaran masuk. Silakan verifikasi ketersediaan jadwal."
                )
            )

            withContext(Dispatchers.Main) {
                _uiNotification.value = "Registrasi Berhasil! No: $randReg. WhatsApp dikirim ke $hp!"
            }
        }
    }

    fun updateStatusNikah(pendaftaran: PendaftaranNikah, statusBaru: String, catatan: String = "") {
        viewModelScope.launch(Dispatchers.IO) {
            val updated = pendaftaran.copy(statusProses = statusBaru, catatanStatus = catatan)
            repository.updatePendaftaranNikah(updated)
            withContext(Dispatchers.Main) {
                _uiNotification.value = "Status pendaftaran catin ${pendaftaran.namaSuami} diupdate ke: $statusBaru"
            }
        }
    }

    fun hapusPendaftaranNikah(pendaftaran: PendaftaranNikah) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deletePendaftaranNikah(pendaftaran)
            withContext(Dispatchers.Main) {
                _uiNotification.value = "Data pendaftaran ${pendaftaran.namaSuami} berhasil dihapus."
            }
        }
    }

    // --- Modul BINWIN ---
    fun daftarBinwinPeserta(binwinId: Int, nama: String, nik: String, email: String, hp: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val pNo = "CERT-BINWIN-${System.currentTimeMillis().toString().takeLast(6)}"
            repository.insertBinwinPeserta(
                BinwinPeserta(
                    binwinId = binwinId,
                    namaPeserta = nama,
                    nik = nik,
                    email = email,
                    noHp = hp,
                    statusAbsen = false,
                    sertifikatNomor = pNo
                )
            )
            withContext(Dispatchers.Main) {
                _uiNotification.value = "Peserta $nama berhasil didaftarkan ke BINWIN. No Sertifikat Cadangan: $pNo."
            }
        }
    }

    fun updateAbsenBinwin(peserta: BinwinPeserta, hadir: Boolean) {
        viewModelScope.launch(Dispatchers.IO) {
            val updated = peserta.copy(statusAbsen = hadir)
            repository.updateBinwinPeserta(updated)
            withContext(Dispatchers.Main) {
                _uiNotification.value = "Absensi peserta ${peserta.namaPeserta}: ${if (hadir) "Hadir" else "Alfa"}"
            }
        }
    }

    fun tambahBinwin(judul: String, tanggal: String, lokasi: String, kuota: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertBinwin(
                Binwin(
                    namaProgram = judul,
                    tanggalPelaksanaan = tanggal,
                    lokasiBinwin = lokasi,
                    kuotaMaks = kuota,
                    jumlahTerdaftar = 0,
                    statusSelesai = false
                )
            )
            withContext(Dispatchers.Main) {
                _uiNotification.value = "Program BINWIN baru berhasil dijadwalkan!"
            }
        }
    }

    fun updateJadwalPenghuluHadir(jadwal: JadwalPenghulu, status: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val updated = jadwal.copy(statusHadir = status)
            repository.updateJadwalPenghulu(updated)
            withContext(Dispatchers.Main) {
                _uiNotification.value = "Status kehadiran penghulu diupdate ke: $status"
            }
        }
    }

    fun tambahJadwalPenghulu(penghulu: String, pengantin: String, tanggal: String, waktu: String, lokasi: String) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertJadwalPenghulu(
                JadwalPenghulu(
                    namaPenghulu = penghulu,
                    namaCalonPengantin = pengantin,
                    tanggalAkad = tanggal,
                    waktuAkad = waktu,
                    lokasiAkad = lokasi,
                    statusHadir = "Menunggu",
                    catatanReminder = "Penugasan baru oleh Kepala KUA."
                )
            )
            withContext(Dispatchers.Main) {
                _uiNotification.value = "Penugasan Penghulu $penghulu ditambahkan!"
            }
        }
    }

    // --- Modul Surat Menyurat ---
    fun buatSuratBaru(jenis: String, pemohon: String, isi: String) {
        val count = (100..999).random()
        val num = "B-$count/Kua.08.09.05/PW.01/05/2026"
        val userSign = if (_currentUser.value?.role == "Kepala KUA") _currentUser.value?.namaLengkap ?: "" else "Drs. H. M. Solihin, M.Sy."
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertSuratMenyurat(
                SuratMenyurat(
                    jenisSurat = jenis,
                    nomorSurat = num,
                    namaPemohon = pemohon,
                    tanggalDibuat = "2026-05-24",
                    templateContent = isi,
                    qrCodePath = "QR_KUA_$count",
                    isSigned = true,
                    signingAuthority = "$userSign (Kepala KUA)"
                )
            )
            withContext(Dispatchers.Main) {
                _uiNotification.value = "Surat $jenis Berhasil dibuat dengan Nomor Surat otomatis: $num"
            }
        }
    }

    fun editSuratTemplate(surat: SuratMenyurat, isiBaru: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val updated = surat.copy(templateContent = isiBaru)
            repository.updateSuratMenyurat(updated)
            withContext(Dispatchers.Main) {
                _uiNotification.value = "Draft Surat template berhasil diupdate!"
            }
        }
    }

    // --- Modul Penyuluhan Agama ---
    fun tambahPenyuluhKegiatan(judul: String, tanggal: String, lokasi: String, point: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val userLengkap = _currentUser.value?.namaLengkap ?: "Hj. Siti Aminah, S.Ag."
            repository.insertKegiatanPenyuluh(
                KegiatanPenyuluh(
                    namaPenyuluh = userLengkap,
                    judulPenyuluhan = judul,
                    tanggalPenyuluhan = tanggal,
                    lokasiPenyuluhan = lokasi,
                    skpPoint = point,
                    dokumentasiUrl = "#",
                    statusPersetujuan = false
                )
            )
            withContext(Dispatchers.Main) {
                _uiNotification.value = "Kegiatan penyuluhan terkirim! Menunggu SKP disetujui Kepala KUA."
            }
        }
    }

    fun setujuiSkpKegiatan(kegiatan: KegiatanPenyuluh) {
        viewModelScope.launch(Dispatchers.IO) {
            val updated = kegiatan.copy(statusPersetujuan = true)
            repository.updateKegiatanPenyuluh(updated)
            withContext(Dispatchers.Main) {
                _uiNotification.value = "Persetujuan SKP Kegiatan Penyuluh berhasil diverifikasi!"
            }
        }
    }

    // --- Arsip Digital ---
    fun tambahArsipDigital(nama: String, kategori: String, format: String, ukuran: String) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertArsipDigital(
                ArsipDigital(
                    namaDoc = nama,
                    kategoriArsip = kategori,
                    formatFile = format,
                    tanggalUnggah = "2026-05-24",
                    downloadUrl = "#",
                    ukuranFile = ukuran
                )
            )
            withContext(Dispatchers.Main) {
                _uiNotification.value = "Unggah file arsip berhasil!"
            }
        }
    }

    fun filterArsipQuery(query: String) {
        _searchQueryArsip.value = query
    }

    // --- Wakaf dan Zakat ---
    fun tambahWakafZakat(tipe: String, donatur: String, nazhir: String, objek: String, lokasi: String) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertWakafZakat(
                WakafZakat(
                    tipe = tipe,
                    namaDonaturOrWakif = donatur,
                    namaNazhir = nazhir,
                    detailObjek = objek,
                    lokasiTanah = lokasi,
                    statusSertifikat = if (tipe == "Wakaf") "Proses KUA" else "Selesai (Disalurkan)"
                )
            )
            withContext(Dispatchers.Main) {
                _uiNotification.value = "Data Wakaf/Zakat donatur $donatur berhasil direkap!"
            }
        }
    }

    // --- Pengaduan ---
    fun kirimPengaduan(nama: String, email: String, isi: String) {
        val randCode = "ADU-${(1000..9999).random()}"
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertPengaduan(
                Pengaduan(
                    namaPengadu = nama,
                    email = email,
                    isiAduan = isi,
                    tanggalAduan = "2026-05-24",
                    trackingCode = randCode,
                    statusTracking = "Baru",
                    balasanAdmin = ""
                )
            )
            withContext(Dispatchers.Main) {
                _uiNotification.value = "Aduan terkirim! Kode tracking Anda: $randCode. Simpan untuk cek status!"
            }
        }
    }

    fun beriTanggapanAduan(pengaduan: Pengaduan, tanggapan: String, status: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val updated = pengaduan.copy(balasanAdmin = tanggapan, statusTracking = status)
            repository.updatePengaduan(updated)
            withContext(Dispatchers.Main) {
                _uiNotification.value = "Respon aduan berhasil dikirim! Status tracking: $status"
            }
        }
    }

    // --- Berita ---
    fun tambahBerita(judul: String, ringkasan: String, isi: String, kategori: String) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertBerita(
                Berita(
                    judul = judul,
                    ringkasan = ringkasan,
                    isiContent = isi,
                    kategori = kategori,
                    tanggalTerbit = "2026-05-24"
                )
            )
            withContext(Dispatchers.Main) {
                _uiNotification.value = "Berita/Pengumuman baru dipasang ke homepage!"
            }
        }
    }

    // --- AI Assistant Chat Method ---
    fun sendMessageToAI(text: String) {
        if (text.isBlank()) return

        // Add user message to display chat list
        val currentList = _chatMessages.value.toMutableList()
        currentList.add(ChatMessage(text, true))
        _chatMessages.value = currentList

        _isAiLoading.value = true

        viewModelScope.launch(Dispatchers.IO) {
            val response = repository.askAIAssistant(text)
            withContext(Dispatchers.Main) {
                val updatedList = _chatMessages.value.toMutableList()
                updatedList.add(ChatMessage(response, false))
                _chatMessages.value = updatedList
                _isAiLoading.value = false
            }
        }
    }

    fun clearChat() {
        _chatMessages.value = listOf(
            ChatMessage("Assalamu'alaikum! Di sini Anda dapat berkonsultasi mengenai administrasi pernikahan SIKUA, biaya, jadwal khutbah nikah, atau status ikrar wakaf. Silakan tanya!", false)
        )
    }
}

// Helper models for views
data class ChatMessage(
    val message: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

// Viewmodel Factory pattern for injection
class KuaViewModelFactory(
    private val application: Application,
    private val repository: KuaRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(KuaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return KuaViewModel(application, repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
