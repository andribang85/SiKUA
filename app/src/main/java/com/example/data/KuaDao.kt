package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface KuaDao {

    // --- Users & Masyarakat ---
    @Query("SELECT * FROM users")
    fun getAllUsers(): Flow<List<User>>

    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    suspend fun getUserByUsername(username: String): User?

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): User?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User): Long

    @Update
    suspend fun updateUser(user: User)

    @Query("SELECT * FROM masyarakat")
    fun getAllMasyarakat(): Flow<List<Masyarakat>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMasyarakat(masyarakat: Masyarakat): Long

    // --- Pendaftaran Nikah ---
    @Query("SELECT * FROM pendaftaran_nikah ORDER BY id DESC")
    fun getAllPendaftaranNikah(): Flow<List<PendaftaranNikah>>

    @Query("SELECT * FROM pendaftaran_nikah WHERE nomorRegistrasi = :nomorReg LIMIT 1")
    suspend fun getPendaftaranNikahByNoReg(nomorReg: String): PendaftaranNikah?

    @Query("SELECT COUNT(*) FROM pendaftaran_nikah")
    fun getPendaftaranNikahCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPendaftaranNikah(pendaftaran: PendaftaranNikah): Long

    @Update
    suspend fun updatePendaftaranNikah(pendaftaran: PendaftaranNikah)

    @Delete
    suspend fun deletePendaftaranNikah(pendaftaran: PendaftaranNikah)

    // --- Jadwal Penghulu ---
    @Query("SELECT * FROM jadwal_penghulu ORDER BY tanggalAkad ASC, waktuAkad ASC")
    fun getAllJadwalPenghulu(): Flow<List<JadwalPenghulu>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJadwalPenghulu(jadwal: JadwalPenghulu): Long

    @Update
    suspend fun updateJadwalPenghulu(jadwal: JadwalPenghulu)

    @Query("DELETE FROM jadwal_penghulu WHERE id = :id")
    suspend fun deleteJadwalPenghuluById(id: Int)

    // --- Surat Menyurat ---
    @Query("SELECT * FROM surat_menyurat ORDER BY id DESC")
    fun getAllSuratMenyurat(): Flow<List<SuratMenyurat>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSuratMenyurat(surat: SuratMenyurat): Long

    @Update
    suspend fun updateSuratMenyurat(surat: SuratMenyurat)

    // --- Binwin ---
    @Query("SELECT * FROM binwin ORDER BY tanggalPelaksanaan ASC")
    fun getAllBinwin(): Flow<List<Binwin>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBinwin(binwin: Binwin): Long

    @Update
    suspend fun updateBinwin(binwin: Binwin)

    // --- Binwin Peserta ---
    @Query("SELECT * FROM binwin_peserta WHERE binwinId = :binwinId")
    fun getPesertaByBinwinId(binwinId: Int): Flow<List<BinwinPeserta>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBinwinPeserta(peserta: BinwinPeserta): Long

    @Update
    suspend fun updateBinwinPeserta(peserta: BinwinPeserta)

    // --- Arsip Digital ---
    @Query("SELECT * FROM arsip_digital ORDER BY id DESC")
    fun getAllArsipDigital(): Flow<List<ArsipDigital>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArsipDigital(arsip: ArsipDigital): Long

    @Query("SELECT * FROM arsip_digital WHERE namaDoc LIKE '%' || :query || '%' OR kategoriArsip LIKE '%' || :query || '%'")
    fun searchArsipDigital(query: String): Flow<List<ArsipDigital>>

    // --- Wakaf dan Zakat ---
    @Query("SELECT * FROM wakaf_zakat ORDER BY id DESC")
    fun getAllWakafZakat(): Flow<List<WakafZakat>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWakafZakat(wakafZakat: WakafZakat): Long

    // --- Pengaduan ---
    @Query("SELECT * FROM pengaduan ORDER BY id DESC")
    fun getAllPengaduan(): Flow<List<Pengaduan>>

    @Query("SELECT * FROM pengaduan WHERE trackingCode = :trackingCode LIMIT 1")
    suspend fun getPengaduanByTrackingCode(trackingCode: String): Pengaduan?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPengaduan(pengaduan: Pengaduan): Long

    @Update
    suspend fun updatePengaduan(pengaduan: Pengaduan)

    // --- Berita ---
    @Query("SELECT * FROM berita ORDER BY id DESC")
    fun getAllBerita(): Flow<List<Berita>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBerita(berita: Berita): Long

    // --- Kegiatan Penyuluh ---
    @Query("SELECT * FROM kegiatan_penyuluh ORDER BY tanggalPenyuluhan DESC")
    fun getAllKegiatanPenyuluh(): Flow<List<KegiatanPenyuluh>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertKegiatanPenyuluh(kegiatan: KegiatanPenyuluh): Long

    @Update
    suspend fun updateKegiatanPenyuluh(kegiatan: KegiatanPenyuluh)
}
