package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val username: String,
    val role: String, // Admin, Kepala KUA, Penghulu, Penyuluh Agama, Operator, Masyarakat
    val email: String,
    val namaLengkap: String,
    val passwordPlain: String, // Simplified for offline/prototype demonstration
    val otpCode: String = "",
    val isVerified: Boolean = false
)

@Entity(tableName = "masyarakat")
data class Masyarakat(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nik: String,
    val namaLengkap: String,
    val alamat: String,
    val noHp: String,
    val tempatLahir: String,
    val tanggalLahir: String,
    val email: String
)

@Entity(tableName = "pendaftaran_nikah")
data class PendaftaranNikah(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nomorRegistrasi: String,
    val namaSuami: String,
    val nikSuami: String,
    val tempatTtlSuami: String,
    val alamatSuami: String,
    val namaIstri: String,
    val nikIstri: String,
    val tempatTtlIstri: String,
    val alamatIstri: String,
    val noHp: String,
    val waliNikah: String,
    val lokasiAkad: String,
    val tanggalAkad: String,
    val statusProses: String, // Draf, Validasi Berkas, Verifikasi, Disetujui, Selesai
    val pasFotoPath: String = "",
    val ktpPath: String = "",
    val kkPath: String = "",
    val suratPengantarPath: String = "",
    val n1n4Path: String = "",
    val catatanStatus: String = ""
)

@Entity(tableName = "jadwal_penghulu")
data class JadwalPenghulu(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val namaPenghulu: String,
    val namaCalonPengantin: String,
    val tanggalAkad: String,
    val waktuAkad: String,
    val lokasiAkad: String,
    val statusHadir: String, // Menunggu, Hadir, Berhalangan
    val catatanReminder: String = ""
)

@Entity(tableName = "surat_menyurat")
data class SuratMenyurat(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val jenisSurat: String, // Rekomendasi Nikah, Surat Dispensasi, Surat Keterangan, Surat Pengantar, Surat Tugas
    val nomorSurat: String,
    val namaPemohon: String,
    val tanggalDibuat: String,
    val templateContent: String,
    val qrCodePath: String = "",
    val isSigned: Boolean = false,
    val signingAuthority: String = ""
)

@Entity(tableName = "binwin")
data class Binwin(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val namaProgram: String,
    val tanggalPelaksanaan: String,
    val lokasiBinwin: String,
    val kuotaMaks: Int,
    val jumlahTerdaftar: Int,
    val statusSelesai: Boolean = false
)

@Entity(tableName = "binwin_peserta")
data class BinwinPeserta(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val binwinId: Int,
    val namaPeserta: String,
    val nik: String,
    val email: String,
    val noHp: String,
    val statusAbsen: Boolean = false,
    val sertifikatNomor: String = ""
)

@Entity(tableName = "arsip_digital")
data class ArsipDigital(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val namaDoc: String,
    val kategoriArsip: String, // Pernikahan, Wakaf, Bimbingan, Surat, Laporan
    val formatFile: String, // PDF, DOCX, JPG
    val tanggalUnggah: String,
    val downloadUrl: String,
    val ukuranFile: String
)

@Entity(tableName = "wakaf_zakat")
data class WakafZakat(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val tipe: String, // Wakaf, Zakat
    val namaDonaturOrWakif: String,
    val namaNazhir: String = "",
    val detailObjek: String, // e.g. "Tanah Masjid 500m2", "Zakat Maal Rp 1.500.000"
    val lokasiTanah: String = "",
    val statusSertifikat: String = "" // Bersertifikat, Proses, Selesai (Disalurkan)
)

@Entity(tableName = "pengaduan")
data class Pengaduan(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val namaPengadu: String,
    val email: String,
    val isiAduan: String,
    val tanggalAduan: String,
    val fileBuktiPath: String = "",
    val trackingCode: String,
    val statusTracking: String, // Baru, Diproses, Selesai
    val balasanAdmin: String = ""
)

@Entity(tableName = "berita")
data class Berita(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val judul: String,
    val ringkasan: String,
    val isiContent: String,
    val kategori: String, // Pengumuman, Berita, Galeri
    val tanggalTerbit: String,
    val imgRes: String = ""
)

@Entity(tableName = "kegiatan_penyuluh")
data class KegiatanPenyuluh(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val namaPenyuluh: String,
    val judulPenyuluhan: String,
    val tanggalPenyuluhan: String,
    val lokasiPenyuluhan: String,
    val dokumentasiUrl: String = "",
    val skpPoint: Int = 10,
    val statusPersetujuan: Boolean = false
)
