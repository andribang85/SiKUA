package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        User::class,
        Masyarakat::class,
        PendaftaranNikah::class,
        JadwalPenghulu::class,
        SuratMenyurat::class,
        Binwin::class,
        BinwinPeserta::class,
        ArsipDigital::class,
        WakafZakat::class,
        Pengaduan::class,
        Berita::class,
        KegiatanPenyuluh::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun kuaDao(): KuaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kua_kedondong_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                
                // Trigger background seeding check
                scope.launch(Dispatchers.IO) {
                    seedDatabaseIfEmpty(instance.kuaDao())
                }
                
                instance
            }
        }

        private suspend fun seedDatabaseIfEmpty(dao: KuaDao) {
            // Check if users table is empty to decide whether to seed
            val existing = dao.getUserByUsername("admin")
            if (existing != null) return // Already seeded
            
            // 1. Seed Multi Users (All roles)
            val defaultUsers = listOf(
                User(username = "admin", role = "Admin", email = "admin.kua@kemenaq.go.id", namaLengkap = "H. Ahmad Fauzi, S.Ag.", passwordPlain = "admin123", isVerified = true),
                User(username = "kepala", role = "Kepala KUA", email = "kepala.kua@kemenag.go.id", namaLengkap = "Drs. H. M. Solihin, M.Sy.", passwordPlain = "kepala123", isVerified = true),
                User(username = "penghulu1", role = "Penghulu", email = "ruslan.penghulu@kemenag.go.id", namaLengkap = "Ustadz Ruslan Efendi, S.H.I.", passwordPlain = "penghulu123", isVerified = true),
                User(username = "penyuluh1", role = "Penyuluh Agama", email = "budi.penyuluh@kemenag.go.id", namaLengkap = "Hj. Siti Aminah, S.Ag.", passwordPlain = "penyuluh123", isVerified = true),
                User(username = "operator", role = "Operator", email = "operator.kua@kemenag.go.id", namaLengkap = "Eko Prasetyo, S.Kom.", passwordPlain = "operator123", isVerified = true),
                User(username = "masyarakat", role = "Masyarakat", email = "andribang85@gmail.com", namaLengkap = "Andri Wijaya", passwordPlain = "user123", isVerified = true)
            )
            for (u in defaultUsers) dao.insertUser(u)

            // 2. Seed Masyarakat profile
            dao.insertMasyarakat(
                Masyarakat(
                    nik = "1809052405850001",
                    namaLengkap = "Andri Wijaya",
                    alamat = "Desa Kedondong RT 02/01, Kecamatan Kedondong, Pesawaran, Lampung",
                    noHp = "081234567890",
                    tempatLahir = "Pesawaran",
                    tanggalLahir = "24-05-1985",
                    email = "andribang85@gmail.com"
                )
            )

            // 3. Seed Pendaftaran Nikah Online (Some mock entries in active pipeline)
            val nikahs = listOf(
                PendaftaranNikah(
                    nomorRegistrasi = "REG-KUA-KDD-20260501",
                    namaSuami = "Rahmat Hidayat",
                    nikSuami = "1809051212950002",
                    tempatTtlSuami = "Sukaraja, 12-12-1995",
                    alamatSuami = "Desa Sukaraja, Kedondong",
                    namaIstri = "Fatimah Az-Zahra",
                    nikIstri = "1809050505980003",
                    tempatTtlIstri = "Kedondong, 05-05-1998",
                    alamatIstri = "Desa Kedondong, Kedondong",
                    noHp = "082345678901",
                    waliNikah = "Ahmad Mudzakir (Ayah Kandung)",
                    lokasiAkad = "Masjid Jami' Al-Ittihad, Kedondong",
                    tanggalAkad = "2026-06-10",
                    statusProses = "Verifikasi",
                    catatanStatus = "Dokumen pendaftaran lengkap. Menunggu kehadiran wali untuk verifikasi berkas asli."
                ),
                PendaftaranNikah(
                    nomorRegistrasi = "REG-KUA-KDD-20260502",
                    namaSuami = "Budi Hartono",
                    nikSuami = "1809050101900004",
                    tempatTtlSuami = "Gedong Tataan, 01-01-1990",
                    alamatSuami = "Desa Bernung, Gedong Tataan",
                    namaIstri = "Siti Rahmawati",
                    nikIstri = "1809052010940005",
                    tempatTtlIstri = "Kedondong, 20-10-1994",
                    alamatIstri = "Desa Sinar Harapan, Kedondong",
                    noHp = "081398765432",
                    waliNikah = "Mulyadi (Paman)",
                    lokasiAkad = "Kantor KUA Kecamatan Kedondong (Balai Nikah)",
                    tanggalAkad = "2026-05-28",
                    statusProses = "Disetujui",
                    catatanStatus = "Berkas selesai divalidasi. Jadwal menikah dikonfirmasi dengan Penghulu."
                ),
                PendaftaranNikah(
                    nomorRegistrasi = "REG-KUA-KDD-20260503",
                    namaSuami = "Andri Wijaya",
                    nikSuami = "1809052405850001",
                    tempatTtlSuami = "Pesawaran, 24-05-1985",
                    alamatSuami = "Desa Kedondong, Pesawaran",
                    namaIstri = "Anisa Lestari",
                    nikIstri = "1809051508900007",
                    tempatTtlIstri = "Pringsewu, 15-08-1990",
                    alamatIstri = "Desa Pringsewu Barat, Pringsewu",
                    noHp = "081234567890",
                    waliNikah = "Abdul Rahman (Kakak Kandung)",
                    lokasiAkad = "Desa Kedondong RT 02 (Kediaman Calon Istri)",
                    tanggalAkad = "2026-06-15",
                    statusProses = "Validasi Berkas",
                    catatanStatus = "Berkas KTP dan KK sedang diverifikasi oleh Operator KUA."
                )
            )
            for (n in nikahs) dao.insertPendaftaranNikah(n)

            // 4. Seed Jadwal Penghulu
            val jadwals = listOf(
                JadwalPenghulu(
                    namaPenghulu = "Ustadz Ruslan Efendi, S.H.I.",
                    namaCalonPengantin = "Budi Hartono & Siti Rahmawati",
                    tanggalAkad = "2026-05-28",
                    waktuAkad = "09:00 WIB",
                    lokasiAkad = "Balai Nikah KUA Kedondong",
                    statusHadir = "Hadir",
                    catatanReminder = "Konfirmasi akad nikah di Balai Nikah. Siapkan teks khuthbah nikah."
                ),
                JadwalPenghulu(
                    namaPenghulu = "Drs. H. M. Solihin, M.Sy.",
                    namaCalonPengantin = "Rahmat Hidayat & Fatimah Az-Zahra",
                    tanggalAkad = "2026-06-10",
                    waktuAkad = "10:00 WIB",
                    lokasiAkad = "Masjid Jami' Al-Ittihad, Kedondong",
                    statusHadir = "Menunggu",
                    catatanReminder = "Akad nikah luar kantor. Koordinasikan dengan panitia masjid."
                )
            )
            for (j in jadwals) dao.insertJadwalPenghulu(j)

            // 5. Seed Surat Menyurat
            val surats = listOf(
                SuratMenyurat(
                    jenisSurat = "Rekomendasi Nikah",
                    nomorSurat = "B-128/Kua.08.09.05/PW.01/05/2026",
                    namaPemohon = "Siti Aminah (Catin Perempuan tujuan KUA Kecamatan Gisting)",
                    tanggalDibuat = "2026-05-20",
                    templateContent = "Menerangkan bahwa berkas administrasi nikah pemohon lengkap untuk menumpang nikah di Kecamatan Gisting, Kab. Tanggamus.",
                    qrCodePath = "QR_REC_128",
                    isSigned = true,
                    signingAuthority = "Drs. H. M. Solihin, M.Sy. (Kepala KUA)"
                ),
                SuratMenyurat(
                    jenisSurat = "Surat Tugas",
                    nomorSurat = "B-135/Kua.08.09.05/PW.01/05/2026",
                    namaPemohon = "Ustadz Ruslan Efendi, S.H.I. (Penghulu)",
                    tanggalDibuat = "2026-05-23",
                    templateContent = "Menugaskan Penghulu Ruslan Efendi untuk menghadiri, memimpin, serta mengawasi pelaksanaan akad nikah di luar kantor pada Desa Sinar Harapan.",
                    qrCodePath = "QR_ST_135",
                    isSigned = true,
                    signingAuthority = "Drs. H. M. Solihin, M.Sy. (Kepala KUA)"
                )
            )
            for (s in surats) dao.insertSuratMenyurat(s)

            // 6. Seed Binwin (Bimbingan Perkawinan)
            val binwins = listOf(
                Binwin(
                    namaProgram = "Bimbingan Perkawinan Catin Mandiri - Angkatan VI",
                    tanggalPelaksanaan = "2026-06-03 s/d 2026-06-04",
                    lokasiBinwin = "Aula Utama Kantor KUA Kecamatan Kedondong",
                    kuotaMaks = 25,
                    jumlahTerdaftar = 18,
                    statusSelesai = false
                ),
                Binwin(
                    namaProgram = "Bimbingas Layanan Remaja Usia Sekolah (BRUS)",
                    tanggalPelaksanaan = "2026-05-18",
                    lokasiBinwin = "MA Ma'arif Kedondong, Pesawaran",
                    kuotaMaks = 80,
                    jumlahTerdaftar = 78,
                    statusSelesai = true
                )
            )
            for (b in binwins) {
                val bId = dao.insertBinwin(b).toInt()
                if (b.statusSelesai) {
                    dao.insertBinwinPeserta(
                        BinwinPeserta(
                            binwinId = bId,
                            namaPeserta = "Rahmat Hidayat",
                            nik = "1809051212950002",
                            email = "rahmat.h@gmail.com",
                            noHp = "082345678901",
                            statusAbsen = true,
                            sertifikatNomor = "CERT-BINWIN-2026-0518-001"
                        )
                    )
                    dao.insertBinwinPeserta(
                        BinwinPeserta(
                            binwinId = bId,
                            namaPeserta = "Fatimah Az-Zahra",
                            nik = "1809050505980003",
                            email = "fatimah.zahra@gmail.com",
                            noHp = "082345678902",
                            statusAbsen = true,
                            sertifikatNomor = "CERT-BINWIN-2026-0518-002"
                        )
                    )
                }
            }

            // 7. Seed Arsip Digital
            val arsips = listOf(
                ArsipDigital(namaDoc = "Laporan Pernikahan Triwulan I 2026", kategoriArsip = "Laporan", formatFile = "PDF", tanggalUnggah = "2026-04-05", downloadUrl = "#", ukuranFile = "1.8 MB"),
                ArsipDigital(namaDoc = "Sertifikat Wakaf Tanah Masjid Al-Muhajirin", kategoriArsip = "Wakaf", formatFile = "PDF", tanggalUnggah = "2026-03-12", downloadUrl = "#", ukuranFile = "3.2 MB"),
                ArsipDigital(namaDoc = "Materi Bimbingan Sakinah Keluarga", kategoriArsip = "Bimbingan", formatFile = "DOCX", tanggalUnggah = "2026-05-10", downloadUrl = "#", ukuranFile = "850 KB"),
                ArsipDigital(namaDoc = "Surat Rekomendasi Dispensasi Bupati No 12", kategoriArsip = "Surat", formatFile = "PDF", tanggalUnggah = "2026-05-15", downloadUrl = "#", ukuranFile = "1.1 MB")
            )
            for (a in arsips) dao.insertArsipDigital(a)

            // 8. Seed Wakaf dan Zakat
            val wakafs = listOf(
                WakafZakat(tipe = "Wakaf", namaDonaturOrWakif = "H. Supardi", namaNazhir = "Pengurus Baitul Maal Al-Ittihad", detailObjek = "Tanah Kebon Kopi 1200 m2 untuk Ponpes", lokasiTanah = "Desa Sinar Harapan, Kedondong", statusSertifikat = "Proses BPN"),
                WakafZakat(tipe = "Wakaf", namaDonaturOrWakif = "Hj. Ratnasari", namaNazhir = "Yayasan Pendidikan Al-Farabi", detailObjek = "Tanah Bangunan Paud 450 m2", lokasiTanah = "Desa Kedondong RT 03", statusSertifikat = "Sertifikat Terbit"),
                WakafZakat(tipe = "Zakat", namaDonaturOrWakif = "Andri Wijaya", detailObjek = "Zakat Maal Rp 2.500.000", statusSertifikat = "Selesai (Disalurkan)")
            )
            for (w in wakafs) dao.insertWakafZakat(w)

            // 9. Seed Pengaduan
            dao.insertPengaduan(
                Pengaduan(
                    namaPengadu = "Junaidi Syahputra",
                    email = "junaidi.syah@gmail.com",
                    isiAduan = "Mohon bimbingan bapak kepala, ada kendala pengurusan surat pengantar wali nikah luar daerah di desa.",
                    tanggalAduan = "2026-05-22",
                    trackingCode = "A-20260522-872",
                    statusTracking = "Diproses",
                    balasanAdmin = "Waalaikumussalam Bpk Junaidi, petunjuk pengisian N1-N4 luar daerah dapat diakses via menu pendaftaran nikah online kami. Tim operator kami sudah mengirim panduan lengkap ke email Anda."
                )
            )

            // 10. Seed Berita & Informasi
            val beritas = listOf(
                Berita(
                    judul = "KUA Kedondong Luncurkan Sistem Informasi Pelayanan Nikah Online",
                    ringkasan = "Dalam rangka digitalisasi layanan Kemenag RI, Kantor Urusan Agama (KUA) Kecamatan Kedondong resmi merilis aplikasi SIKUA.",
                    isiContent = "Dengan aplikasi SIKUA (Sistem Informasi KUA Kecamatan Kedondong), masyarakat dapat dengan mudah mendaftarkan nikah dari rumah, mengecek berkas secara mandiri, melihat ketersediaan jadwal penghulu, berpartisipasi dalam bimbingan nikah (BINWIN), dan mengadukan masalah secara online. Aplikasi ini didukung oleh kecerdasan buatan (AI Assistant) untuk melayani tanya jawab masyarakat 24 jam penuh.",
                    kategori = "Berita",
                    tanggalTerbit = "2026-05-24",
                    imgRes = "https://raw.githubusercontent.com/andribang85/assets/main/kua_hero.jpg"
                ),
                Berita(
                    judul = "Syarat Terbaru Pendaftaran Nikah Berdasarkan PMA No. 20 Tahun 2019",
                    ringkasan = "Syarat administrasi pendaftaran pernikahan online di KUA Kedondong wajib melampirkan berkas N1-N4 asli dan pas foto background biru.",
                    isiContent = "Sesuai dengan Peraturan Menteri Agama (PMA) No. 20 Tahun 2019 tentang Pencatatan Pernikahan, pendaftaran nikah dilakukan paling lambat 10 hari kerja sebelum tanggal akad nikah dilaksanakan. Apabila kurang dari 10 hari, harus melampirkan surat dispensasi dari camat setempat. Berkas yang harus dikirim secara fisik mencakup surat pengantar lurah (N1), persetujuan calon mempelai (N2), izin orang tua (N3), serta pas foto berlatar belakang warna biru ukuran 2x3 (4 lembar) dan 4x6 (2 lembar).",
                    kategori = "Pengumuman",
                    tanggalTerbit = "2026-05-21"
                ),
                Berita(
                    judul = "Bimbingan Remaja Usia Sekolah di MA Ma'arif Kedondong",
                    ringkasan = "Penyuluh KUA Kedondong mengadakan seminar edukasi bimbingan sakina dini guna menekan angka pernikahan dini dan stunting.",
                    isiContent = "Sebagai wujud komitmen menekan laju pernikahan dini di Kabupaten Pesawaran, KUA Kecamatan Kedondong bekerja sama dengan puskesmas untuk mengedukasi siswa sekolah akan bahaya pernikahan dini bagi kesehatan fisik serta pencegahan resiko stunting pada anak.",
                    kategori = "Galeri",
                    tanggalTerbit = "2026-05-18",
                    imgRes = "https://raw.githubusercontent.com/andribang85/assets/main/kua_binwin.jpg"
                )
            )
            for (b in beritas) dao.insertBerita(b)

            // 11. Seed Kegiatan Penyuluh
            dao.insertKegiatanPenyuluh(
                KegiatanPenyuluh(
                    namaPenyuluh = "Hj. Siti Aminah, S.Ag.",
                    judulPenyuluhan = "Penyuluhan Zakat Produktif Bagi Kelompok Tani Desa Sukamaju",
                    tanggalPenyuluhan = "2026-05-15",
                    lokasiPenyuluhan = "Majelis Taklim Ar-Raudhah, Desa Sukamaju",
                    dokumentasiUrl = "#",
                    skpPoint = 15,
                    statusPersetujuan = true
                )
            )
        }
    }
}
