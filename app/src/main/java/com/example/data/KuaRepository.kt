package com.example.data

import com.example.api.GeminiClient
import kotlinx.coroutines.flow.Flow

class KuaRepository(private val kuaDao: KuaDao) {

    // Users & Masyarakat
    val allUsers: Flow<List<User>> = kuaDao.getAllUsers()
    val allMasyarakat: Flow<List<Masyarakat>> = kuaDao.getAllMasyarakat()

    suspend fun getUserByUsername(username: String): User? = kuaDao.getUserByUsername(username)
    suspend fun getUserByEmail(email: String): User? = kuaDao.getUserByEmail(email)
    suspend fun insertUser(user: User): Long = kuaDao.insertUser(user)
    suspend fun updateUser(user: User) = kuaDao.updateUser(user)
    suspend fun insertMasyarakat(masyarakat: Masyarakat): Long = kuaDao.insertMasyarakat(masyarakat)

    // Pendaftaran Nikah
    val allPendaftaranNikah: Flow<List<PendaftaranNikah>> = kuaDao.getAllPendaftaranNikah()
    val pendaftaranCount: Flow<Int> = kuaDao.getPendaftaranNikahCount()

    suspend fun getPendaftaranNikahByNoReg(nomorReg: String): PendaftaranNikah? =
        kuaDao.getPendaftaranNikahByNoReg(nomorReg)

    suspend fun insertPendaftaranNikah(pendaftaran: PendaftaranNikah): Long =
        kuaDao.insertPendaftaranNikah(pendaftaran)

    suspend fun updatePendaftaranNikah(pendaftaran: PendaftaranNikah) =
        kuaDao.updatePendaftaranNikah(pendaftaran)

    suspend fun deletePendaftaranNikah(pendaftaran: PendaftaranNikah) =
        kuaDao.deletePendaftaranNikah(pendaftaran)

    // Jadwal Penghulu
    val allJadwalPenghulu: Flow<List<JadwalPenghulu>> = kuaDao.getAllJadwalPenghulu()
    suspend fun insertJadwalPenghulu(jadwal: JadwalPenghulu) = kuaDao.insertJadwalPenghulu(jadwal)
    suspend fun updateJadwalPenghulu(jadwal: JadwalPenghulu) = kuaDao.updateJadwalPenghulu(jadwal)
    suspend fun deleteJadwalPenghuluById(id: Int) = kuaDao.deleteJadwalPenghuluById(id)

    // Surat Menyurat
    val allSuratMenyurat: Flow<List<SuratMenyurat>> = kuaDao.getAllSuratMenyurat()
    suspend fun insertSuratMenyurat(surat: SuratMenyurat) = kuaDao.insertSuratMenyurat(surat)
    suspend fun updateSuratMenyurat(surat: SuratMenyurat) = kuaDao.updateSuratMenyurat(surat)

    // Binwin
    val allBinwin: Flow<List<Binwin>> = kuaDao.getAllBinwin()
    suspend fun insertBinwin(binwin: Binwin) = kuaDao.insertBinwin(binwin)
    suspend fun updateBinwin(binwin: Binwin) = kuaDao.updateBinwin(binwin)

    // Binwin Peserta
    fun getPesertaByBinwinId(binwinId: Int): Flow<List<BinwinPeserta>> = kuaDao.getPesertaByBinwinId(binwinId)
    suspend fun insertBinwinPeserta(peserta: BinwinPeserta) = kuaDao.insertBinwinPeserta(peserta)
    suspend fun updateBinwinPeserta(peserta: BinwinPeserta) = kuaDao.updateBinwinPeserta(peserta)

    // Arsip Digital
    val allArsipDigital: Flow<List<ArsipDigital>> = kuaDao.getAllArsipDigital()
    suspend fun insertArsipDigital(arsip: ArsipDigital) = kuaDao.insertArsipDigital(arsip)
    fun searchArsipDigital(query: String): Flow<List<ArsipDigital>> = kuaDao.searchArsipDigital(query)

    // Wakaf dan Zakat
    val allWakafZakat: Flow<List<WakafZakat>> = kuaDao.getAllWakafZakat()
    suspend fun insertWakafZakat(wakafZakat: WakafZakat) = kuaDao.insertWakafZakat(wakafZakat)

    // Pengaduan
    val allPengaduan: Flow<List<Pengaduan>> = kuaDao.getAllPengaduan()
    suspend fun getPengaduanByTrackingCode(trackingCode: String): Pengaduan? = kuaDao.getPengaduanByTrackingCode(trackingCode)
    suspend fun insertPengaduan(pengaduan: Pengaduan) = kuaDao.insertPengaduan(pengaduan)
    suspend fun updatePengaduan(pengaduan: Pengaduan) = kuaDao.updatePengaduan(pengaduan)

    // Berita
    val allBerita: Flow<List<Berita>> = kuaDao.getAllBerita()
    suspend fun insertBerita(berita: Berita) = kuaDao.insertBerita(berita)

    // Kegiatan Penyuluh
    val allKegiatanPenyuluh: Flow<List<KegiatanPenyuluh>> = kuaDao.getAllKegiatanPenyuluh()
    suspend fun insertKegiatanPenyuluh(kegiatan: KegiatanPenyuluh) = kuaDao.insertKegiatanPenyuluh(kegiatan)
    suspend fun updateKegiatanPenyuluh(kegiatan: KegiatanPenyuluh) = kuaDao.updateKegiatanPenyuluh(kegiatan)

    // AI Assistant call
    suspend fun askAIAssistant(prompt: String): String {
        return GeminiClient.askAssistant(prompt)
    }
}
