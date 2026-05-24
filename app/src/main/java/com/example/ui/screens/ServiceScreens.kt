package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.*
import com.example.ui.KuaViewModel
import com.example.ui.components.ElegantIslamicCard
import com.example.ui.components.IslamicDivider
import com.example.ui.theme.EmeraldGreenPrimary
import com.example.ui.theme.ElegantGold

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PendaftaranNikahScreen(viewModel: KuaViewModel) {
    val nikahList by viewModel.allNikah.collectAsState()
    val user by viewModel.currentUser.collectAsState()

    var showForm by remember { mutableStateOf(false) }
    var selectedNikahReceipt by remember { mutableStateOf<PendaftaranNikah?>(null) }

    // Form inputs
    var namaSuami by remember { mutableStateOf("") }
    var nikSuami by remember { mutableStateOf("") }
    var ttlSuami by remember { mutableStateOf("") }
    var alamatSuami by remember { mutableStateOf("") }

    var namaIstri by remember { mutableStateOf("") }
    var nikIstri by remember { mutableStateOf("") }
    var ttlIstri by remember { mutableStateOf("") }
    var alamatIstri by remember { mutableStateOf("") }

    var noHp by remember { mutableStateOf("") }
    var waliNikah by remember { mutableStateOf("") }
    var lokasiAkad by remember { mutableStateOf("") }
    var tanggalAkad by remember { mutableStateOf("") }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .background(Color(0xFFF1F6F3))
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Modul Pendaftaran Nikah Online",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = EmeraldGreenPrimary,
                modifier = Modifier.weight(1f)
            )

            if (!showForm && user?.role == "Masyarakat") {
                Button(
                    onClick = { showForm = true },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.testTag("apply_nikah_btn")
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Daftar")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Daftar Nikah")
                }
            } else if (showForm) {
                OutlinedButton(
                    onClick = { showForm = false },
                    border = BorderStroke(1.dp, Color.Gray),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Tutup Form", color = Color.Black)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (showForm) {
            ElegantIslamicCard {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Formulir Pendaftaran Nikah Baru",
                        fontWeight = FontWeight.Bold,
                        color = EmeraldGreenPrimary,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Data Calon Suami", fontWeight = FontWeight.Bold, color = ElegantGold, fontSize = 12.sp)
                    OutlinedTextField(
                        value = namaSuami, onValueChange = { namaSuami = it },
                        label = { Text("Nama Lengkap Calon Suami") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = nikSuami, onValueChange = { nikSuami = it },
                        label = { Text("NIK Calon Suami") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = ttlSuami, onValueChange = { ttlSuami = it },
                        label = { Text("Tempat, Tanggal Lahir") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = alamatSuami, onValueChange = { alamatSuami = it },
                        label = { Text("Alamat Tinggal") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Data Calon Istri", fontWeight = FontWeight.Bold, color = ElegantGold, fontSize = 12.sp)
                    OutlinedTextField(
                        value = namaIstri, onValueChange = { namaIstri = it },
                        label = { Text("Nama Lengkap Calon Istri") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = nikIstri, onValueChange = { nikIstri = it },
                        label = { Text("NIK Calon Istri") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = ttlIstri, onValueChange = { ttlIstri = it },
                        label = { Text("Tempat, Tanggal Lahir Calon Istri") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = alamatIstri, onValueChange = { alamatIstri = it },
                        label = { Text("Alamat Tinggal Istri") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Informasi Akad & Wali", fontWeight = FontWeight.Bold, color = ElegantGold, fontSize = 12.sp)
                    OutlinedTextField(
                        value = noHp, onValueChange = { noHp = it },
                        label = { Text("No HP Pasangan (WA)") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = waliNikah, onValueChange = { waliNikah = it },
                        label = { Text("Nama Wali Nikah") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = lokasiAkad, onValueChange = { lokasiAkad = it },
                        label = { Text("Lokasi Akad (Kantor KUA / Masjid / Rumah)") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = tanggalAkad, onValueChange = { tanggalAkad = it },
                        label = { Text("Tanggal Akad (YYYY-MM-DD)") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Scan Berkas Persyaratan (Simulasi checklist terlampir):\n✓ KTP Suami & Istri   ✓ KK   ✓ Pas Foto Latar Biru   ✓ Surat Pengantar (N1-N4)",
                        fontSize = 11.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    Button(
                        onClick = {
                            viewModel.tambahPendaftaranNikah(
                                namaSuami, nikSuami, ttlSuami, alamatSuami,
                                namaIstri, nikIstri, ttlIstri, alamatIstri,
                                noHp, waliNikah, lokasiAkad, tanggalAkad
                            )
                            showForm = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                        modifier = Modifier.fillMaxWidth().testTag("reg_nikah_submit")
                    ) {
                        Text("Kirim Formulir Pendaftaran Online", color = Color.White)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // List pernikahan
        Text(
            text = "Daftar Berkas Pendaftaran Nikah Online",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = Color.Black,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        if (nikahList.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Belum ada rekap pendaftaran nikah.", color = Color.Gray, fontSize = 12.sp)
            }
        } else {
            nikahList.forEach { nikah ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column {
                                Text(
                                    text = nikah.nomorRegistrasi,
                                    fontWeight = FontWeight.Bold,
                                    color = EmeraldGreenPrimary,
                                    fontSize = 14.sp
                                )
                                Text(
                                    text = "Rencana Akad: ${nikah.tanggalAkad}",
                                    fontSize = 11.sp,
                                    color = Color.Gray
                                )
                            }
                            Spacer(modifier = Modifier.weight(1f))

                            // Custom Badge process status
                            val isApproved = nikah.statusProses == "Disetujui" || nikah.statusProses == "Selesai"
                            Box(
                                modifier = Modifier
                                    .background(
                                        color = if (isApproved) Color(0xFFE8F5E9) else Color(0xFFFFF3E0),
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                    .padding(vertical = 4.dp, horizontal = 10.dp)
                            ) {
                                Text(
                                    text = nikah.statusProses,
                                    fontSize = 10.sp,
                                    color = if (isApproved) Color(0xFF2E7D32) else Color(0xFFEF6C00),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Calon Suami: ${nikah.namaSuami} (NIK: ${nikah.nikSuami})",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "Calon Istri: ${nikah.namaIstri} (NIK: ${nikah.nikIstri})",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "Lokasi: ${nikah.lokasiAkad}",
                            fontSize = 12.sp,
                            color = Color.DarkGray
                        )

                        Text(
                            text = "Catatan: ${nikah.catatanStatus}",
                            fontSize = 11.sp,
                            color = Color.Gray,
                            modifier = Modifier.padding(top = 4.dp)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Interactive administrative options
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { selectedNikahReceipt = nikah },
                                colors = ButtonDefaults.buttonColors(containerColor = ElegantGold),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.height(36.dp)
                            ) {
                                Icon(Icons.Default.Print, contentDescription = "Bukti", modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Bukti Cetak", fontSize = 11.sp, color = Color.Black)
                            }

                            // If administrative account (Admin or Operator), let them change verification state
                            if (user?.role == "Admin" || user?.role == "Operator" || user?.role == "Kepala KUA") {
                                var stateMenuExpanded by remember { mutableStateOf(false) }

                                Box {
                                    Button(
                                        onClick = { stateMenuExpanded = true },
                                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier.height(36.dp)
                                    ) {
                                        Text("Ubah Status", fontSize = 11.sp)
                                        Icon(Icons.Default.ArrowDropDown, contentDescription = "Expand", modifier = Modifier.size(14.dp))
                                    }

                                    DropdownMenu(
                                        expanded = stateMenuExpanded,
                                        onDismissRequest = { stateMenuExpanded = false }
                                    ) {
                                        listOf("Validasi Berkas", "Verifikasi", "Disetujui", "Selesai").forEach { stat ->
                                            DropdownMenuItem(
                                                text = { Text(stat) },
                                                onClick = {
                                                    viewModel.updateStatusNikah(
                                                        nikah, stat,
                                                        "Verifikasi oleh ${user?.namaLengkap}. Status berkas: aman."
                                                    )
                                                    stateMenuExpanded = false
                                                }
                                            )
                                        }
                                    }
                                }

                                Button(
                                    onClick = { viewModel.hapusPendaftaranNikah(nikah) },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F)),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.height(36.dp)
                                ) {
                                    Icon(Icons.Default.Delete, contentDescription = "Hapus", tint = Color.White, modifier = Modifier.size(14.dp))
                                }
                            }
                        }
                    }
                }
            }
        }

        // Receipt dialog Popup (Print receipt with REG number and simulated QR Barcode)
        selectedNikahReceipt?.let { doc ->
            AlertDialog(
                onDismissRequest = { selectedNikahReceipt = null },
                confirmButton = {
                    TextButton(onClick = { selectedNikahReceipt = null }) {
                        Text("Tutup", color = EmeraldGreenPrimary)
                    }
                },
                title = {
                    Text(
                        "Resi Resmi Pendaftaran Online",
                        fontWeight = FontWeight.Bold,
                        color = EmeraldGreenPrimary,
                        fontSize = 16.sp
                    )
                },
                text = {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, ElegantGold, RoundedCornerShape(12.dp))
                            .background(Color.White)
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "KANTOR URUSAN AGAMA KEC. KEDONDONG",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "KABUPATEN PESAWARAN, LAMPUNG",
                            fontSize = 10.sp,
                            textAlign = TextAlign.Center
                        )
                        IslamicDivider()

                        Icon(
                            imageVector = Icons.Default.QrCode,
                            contentDescription = "QR Code Document verification",
                            tint = Color.Black,
                            modifier = Modifier.size(100.dp)
                        )

                        Text(
                            text = doc.nomorRegistrasi,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = EmeraldGreenPrimary,
                            modifier = Modifier.padding(top = 8.dp)
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Suami: ${doc.namaSuami}\nIstri: ${doc.namaIstri}\nLokasi: ${doc.lokasiAkad}\nTanggal Akad: ${doc.tanggalAkad}\nStatus: ${doc.statusProses}",
                            fontSize = 11.sp,
                            color = Color.Black,
                            textAlign = TextAlign.Center,
                            lineHeight = 16.sp
                        )

                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "✓ TANDA TERIMA ELEKTRONIK SAH\nWA Gateway otomatis terkirim ke ${doc.noHp}",
                            fontSize = 9.sp,
                            color = Color.Green.copy(alpha = 0.6f),
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BinwinScreen(viewModel: KuaViewModel) {
    val binwinList by viewModel.allBinwin.collectAsState()
    val user by viewModel.currentUser.collectAsState()

    var showForm by remember { mutableStateOf(false) }
    var selectedCertificateMasyarakat by remember { mutableStateOf<Binwin?>(null) }

    // Participant enrollment states
    var enrollName by remember { mutableStateOf("") }
    var enrollNik by remember { mutableStateOf("") }
    var enrollEmail by remember { mutableStateOf("") }
    var enrollHp by remember { mutableStateOf("") }
    var enrollingBinwinId by remember { mutableStateOf<Int?>(null) }

    // Admin create program states
    var progTitle by remember { mutableStateOf("") }
    var progDate by remember { mutableStateOf("") }
    var progLoc by remember { mutableStateOf("") }
    var progQuota by remember { mutableStateOf("25") }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .background(Color(0xFFF1F6F3))
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Modul Bimbingan Perkawinan (BINWIN)",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = EmeraldGreenPrimary,
                modifier = Modifier.weight(1f)
            )

            if ((user?.role == "Admin" || user?.role == "Operator" || user?.role == "Kepala KUA") && !showForm) {
                Button(
                    onClick = { showForm = true },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.testTag("add_binwin_btn")
                ) {
                    Icon(Icons.Default.Add, contentDescription = "New")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Jadwalkan BINWIN", fontSize = 11.sp)
                }
            } else if (showForm) {
                OutlinedButton(
                    onClick = { showForm = false },
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Tutup", color = Color.Black)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (showForm) {
            ElegantIslamicCard {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Buat Jadwal Bimbingan Perkawinan Baru", fontWeight = FontWeight.Bold, color = EmeraldGreenPrimary, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = progTitle, onValueChange = { progTitle = it },
                        label = { Text("Nama Program (Contoh: Angkatan VI)") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = progDate, onValueChange = { progDate = it },
                        label = { Text("Tanggal Pelaksanaan (Contoh: 28-05-2026)") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = progLoc, onValueChange = { progLoc = it },
                        label = { Text("Lokasi Pembekalan") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = progQuota, onValueChange = { progQuota = it },
                        label = { Text("Kuota Maksimal (Pasang Catin)") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            viewModel.tambahBinwin(progTitle, progDate, progLoc, progQuota.toIntOrNull() ?: 25)
                            showForm = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Pasang Jadwal Program", color = Color.White)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // List schedules
        binwinList.forEach { program ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = program.namaProgram,
                            fontWeight = FontWeight.Bold,
                            color = EmeraldGreenPrimary,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "📅 Tanggal: ${program.tanggalPelaksanaan}",
                            fontSize = 11.sp,
                            color = Color.DarkGray,
                            modifier = Modifier.padding(top = 3.dp)
                        )
                        Text(
                            text = "📍 Aula: ${program.lokasiBinwin}",
                            fontSize = 11.sp,
                            color = Color.DarkGray
                        )
                        Text(
                            text = "👥 Kuota: ${program.kuotaMaks} Pasang Catin | Status: ${if (program.statusSelesai) "Selesai" else "Membuka Pendaftaran"}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (program.statusSelesai) Color.Gray else ElegantGold,
                            modifier = Modifier.padding(top = 3.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            if (user?.role == "Masyarakat" && !program.statusSelesai) {
                                Button(
                                    onClick = { enrollingBinwinId = program.id },
                                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.height(36.dp)
                                ) {
                                    Text("Gabung Kelas Online", fontSize = 11.sp)
                                }
                            }

                            if (program.statusSelesai) {
                                Button(
                                    onClick = { selectedCertificateMasyarakat = program },
                                    colors = ButtonDefaults.buttonColors(containerColor = ElegantGold),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.height(36.dp)
                                ) {
                                    Icon(Icons.Default.WorkspacePremium, contentDescription = "Sertifikat", modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Cetak Sertifikat Digital", fontSize = 11.sp, color = Color.Black)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Enrollment Dialog
        enrollingBinwinId?.let { bId ->
            AlertDialog(
                onDismissRequest = { enrollingBinwinId = null },
                confirmButton = {
                    Button(
                        onClick = {
                            viewModel.daftarBinwinPeserta(
                                bId,
                                enrollName.ifEmpty { user?.namaLengkap ?: "" },
                                enrollNik,
                                enrollEmail.ifEmpty { user?.email ?: "" },
                                enrollHp
                            )
                            enrollingBinwinId = null
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary)
                    ) {
                        Text("Daftar Sekarang", color = Color.White)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { enrollingBinwinId = null }) {
                        Text("Batal")
                    }
                },
                title = { Text("Formulir Gabung Program BINWIN", fontSize = 14.sp, fontWeight = FontWeight.Bold) },
                text = {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        OutlinedTextField(
                            value = enrollName, onValueChange = { enrollName = it },
                            label = { Text("Nama Lengkat Catin") },
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = enrollNik, onValueChange = { enrollNik = it },
                            label = { Text("NIK") },
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = enrollHp, onValueChange = { enrollHp = it },
                            label = { Text("Nomor HP Aktif") },
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            singleLine = true
                        )
                    }
                }
            )
        }

        // Certificate popup Dialog
        selectedCertificateMasyarakat?.let { b ->
            AlertDialog(
                onDismissRequest = { selectedCertificateMasyarakat = null },
                confirmButton = {
                    TextButton(onClick = { selectedCertificateMasyarakat = null }) {
                        Text("Tutup Sertifikat")
                    }
                },
                title = { Text("Sertifikat Bimbingan Perkawinan Elektronik", textAlign = TextAlign.Center) },
                text = {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(3.dp, ElegantGold, RoundedCornerShape(16.dp))
                            .background(Color(0xFFFCF9F2))
                            .padding(16.dp)
                    ) {
                        Icon(Icons.Default.WorkspacePremium, contentDescription = "Gold Star", tint = ElegantGold, modifier = Modifier.size(54.dp))
                        Text(
                            text = "KEMENTERIAN AGAMA REPUBLIK INDONESIA",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            color = EmeraldGreenPrimary
                        )
                        Text(
                            text = "KANTOR URUSAN AGAMA KECAMATAN KEDONDONG",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Medium,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(bottom = 6.dp)
                        )
                        IslamicDivider()

                        Text(
                            text = "SERTIFIKAT ELEKTRONIK",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        Text(
                            text = "Nomor Seri: SERT/KUA.KDD/2026/0518",
                            fontSize = 8.sp,
                            color = Color.Gray,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        Text(
                            text = "Diberikan Kepada Calon Pengantin:\nAndri Wijaya & Anisa Lestari",
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            textAlign = TextAlign.Center,
                            color = Color.Black
                        )

                        Text(
                            text = "Telah Lulus Mengikuti Pembekalan Keluarga Sakinah Al-Mawaddah\npada: ${b.tanggalPelaksanaan}",
                            fontSize = 10.sp,
                            color = Color.Black,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(top = 8.dp, bottom = 12.dp)
                        )

                        Text(
                            text = "Ditetapkan di Kedondong\nKepala KUA, Drs. H. M. Solihin, M.Sy.\n[Tanda Tangan Elektronik QR Sah]",
                            fontSize = 8.sp,
                            color = EmeraldGreenPrimary,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )

                        Icon(
                            imageVector = Icons.Default.QrCodeScanner,
                            contentDescription = "Validasi QR",
                            tint = Color.Black,
                            modifier = Modifier.size(60.dp).padding(top = 6.dp)
                        )
                    }
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JadwalPenghuluScreen(viewModel: KuaViewModel) {
    val jadwalList by viewModel.allJadwalPenghulu.collectAsState()
    val user by viewModel.currentUser.collectAsState()

    var showForm by remember { mutableStateOf(false) }

    // assign fields
    var assignPenghulu by remember { mutableStateOf("") }
    var assignCatin by remember { mutableStateOf("") }
    var assignTanggal by remember { mutableStateOf("") }
    var assignWaktu by remember { mutableStateOf("") }
    var assignLokasi by remember { mutableStateOf("") }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .background(Color(0xFFF1F6F3))
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Modul Jadwal & Penugasan Penghulu",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = EmeraldGreenPrimary,
                modifier = Modifier.weight(1f)
            )

            if ((user?.role == "Kepala KUA" || user?.role == "Admin" || user?.role == "Operator") && !showForm) {
                Button(
                    onClick = { showForm = true },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Tugas")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Tugaskan", fontSize = 11.sp)
                }
            } else if (showForm) {
                OutlinedButton(
                    onClick = { showForm = false },
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Tutup Form", color = Color.Black)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (showForm) {
            ElegantIslamicCard {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Surat Penugasan Penghulu Baru (E-Office)", fontWeight = FontWeight.Bold, color = EmeraldGreenPrimary)
                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = assignPenghulu, onValueChange = { assignPenghulu = it },
                        label = { Text("Nama Penghulu") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = assignCatin, onValueChange = { assignCatin = it },
                        label = { Text("Nama Catin") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = assignTanggal, onValueChange = { assignTanggal = it },
                        label = { Text("Tanggal Akad (YYYY-MM-DD)") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = assignWaktu, onValueChange = { assignWaktu = it },
                        label = { Text("Waktu Akad (WIB)") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = assignLokasi, onValueChange = { assignLokasi = it },
                        label = { Text("Lokasi Akad") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            viewModel.tambahJadwalPenghulu(
                                assignPenghulu, assignCatin, assignTanggal, assignWaktu, assignLokasi
                            )
                            showForm = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Kirim Surat Tugas Penghulu", color = Color.White)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // List schedules
        jadwalList.forEach { jadwal ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = jadwal.namaPenghulu,
                            fontWeight = FontWeight.Bold,
                            color = EmeraldGreenPrimary,
                            fontSize = 14.sp,
                            modifier = Modifier.weight(1f)
                        )

                        // Status Badge
                        val isConfirm = jadwal.statusHadir == "Hadir"
                        Box(
                            modifier = Modifier
                                .background(
                                    color = if (isConfirm) Color(0xFFE8F5E9) else Color(0xFFFFF3E0),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(vertical = 4.dp, horizontal = 10.dp)
                        ) {
                            Text(
                                text = "Kehadiran: " + jadwal.statusHadir,
                                fontSize = 10.sp,
                                color = if (isConfirm) Color(0xFF2E7D32) else Color(0xFFD84315),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "Mempelai: ${jadwal.namaCalonPengantin}", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text(text = "📅 Tanggal: ${jadwal.tanggalAkad} pukul ${jadwal.waktuAkad}", fontSize = 12.sp, color = Color.DarkGray)
                    Text(text = "📍 Tempat: ${jadwal.lokasiAkad}", fontSize = 12.sp, color = Color.DarkGray)

                    Text(
                        text = "Catatan Kantor: ${jadwal.catatanReminder}",
                        fontSize = 11.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
                    )

                    // If assigned Penghulu logged in, they can set status Hadir
                    if (user?.role == "Penghulu" || user?.role == "Kepala KUA" || user?.role == "Admin") {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { viewModel.updateJadwalPenghuluHadir(jadwal, "Hadir") },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.height(34.dp)
                            ) {
                                Text("Konfirmasi Hadir", fontSize = 10.sp)
                            }
                            Button(
                                onClick = { viewModel.updateJadwalPenghuluHadir(jadwal, "Berhalangan") },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F)),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.height(34.dp)
                            ) {
                                Text("Sampaikan Berhalangan", fontSize = 10.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuratMenyuratScreen(viewModel: KuaViewModel) {
    val suratList by viewModel.allSurat.collectAsState()
    val user by viewModel.currentUser.collectAsState()

    var showForm by remember { mutableStateOf(false) }

    var selectedSuratType by remember { mutableStateOf("Rekomendasi Nikah") }
    var pemohonName by remember { mutableStateOf("") }
    var contentDetail by remember { mutableStateOf("") }

    var printableLetterSelected by remember { mutableStateOf<SuratMenyurat?>(null) }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .background(Color(0xFFF1F6F3))
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Modul Surat Menyurat KUA (E-Office)",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = EmeraldGreenPrimary,
                modifier = Modifier.weight(1f)
            )

            if ((user?.role == "Admin" || user?.role == "Operator" || user?.role == "Kepala KUA") && !showForm) {
                Button(
                    onClick = { showForm = true },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Draft")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Buat Surat", fontSize = 11.sp)
                }
            } else if (showForm) {
                OutlinedButton(
                    onClick = { showForm = false },
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Tutup", color = Color.Black)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (showForm) {
            ElegantIslamicCard {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Draft Surat & Penomoran Otomatis", fontWeight = FontWeight.Bold, color = EmeraldGreenPrimary)
                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Kategori Jenis Surat", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = ElegantGold)
                    val categories = listOf("Rekomendasi Nikah", "Surat Dispensasi", "Surat Keterangan", "Surat Pengantar", "Surat Tugas")
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(vertical = 4.dp)
                    ) {
                        categories.forEach { cat ->
                            FilterChip(
                                selected = selectedSuratType == cat,
                                onClick = { selectedSuratType = cat },
                                label = { Text(cat, fontSize = 10.sp) },
                                modifier = Modifier.padding(horizontal = 4.dp)
                            )
                        }
                    }

                    OutlinedTextField(
                        value = pemohonName, onValueChange = { pemohonName = it },
                        label = { Text("Nama Pemohon / Pembawa Tugas") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = contentDetail, onValueChange = { contentDetail = it },
                        label = { Text("Isi Ringkas Surat / Keterangan Dispensasi") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        maxLines = 4
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            viewModel.buatSuratBaru(selectedSuratType, pemohonName, contentDetail)
                            showForm = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Draft Surat & Tanda Tangan QR", color = Color.White)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // List of emails
        suratList.forEach { surat ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = surat.namaPemohon,
                            fontWeight = FontWeight.Bold,
                            color = EmeraldGreenPrimary,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "Jenis: ${surat.jenisSurat} | No: ${surat.nomorSurat}",
                            fontSize = 11.sp,
                            color = Color.DarkGray
                        )
                        Text(
                            text = "Templete: ${surat.templateContent}",
                            fontSize = 12.sp,
                            color = Color.Gray,
                            maxLines = 2,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Button(
                            onClick = { printableLetterSelected = surat },
                            colors = ButtonDefaults.buttonColors(containerColor = ElegantGold),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.height(34.dp)
                        ) {
                            Text("Mock PDF", fontSize = 10.sp, color = Color.Black)
                        }
                    }
                }
            }
        }

        // Printable letter popup Dialog
        printableLetterSelected?.let { s ->
            AlertDialog(
                onDismissRequest = { printableLetterSelected = null },
                confirmButton = {
                    TextButton(onClick = { printableLetterSelected = null }) {
                        Text("Selesai")
                    }
                },
                title = { Text("KEMENTERIAN AGAMA REPUBLIK INDONESIA", textAlign = TextAlign.Center, fontSize = 12.sp, fontWeight = FontWeight.Bold) },
                text = {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, Color.Black, RoundedCornerShape(8.dp))
                            .background(Color.White)
                            .padding(14.dp)
                    ) {
                        Text("KANTOR URUSAN AGAMA KEC. KEDONDONG", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = EmeraldGreenPrimary)
                        Text("Pesawaran, Lampung, Kode Pos 35371", fontSize = 9.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(Color.Black))
                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = s.jenisSurat.uppercase(),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Nomor: ${s.nomorSurat}",
                            fontSize = 10.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )

                        Text(
                            text = "Menyatakan dengan sesungguhnya bahwa pemohon atas nama:\n**${s.namaPemohon}**\n\ndan rincian keterangan:\n${s.templateContent}",
                            fontSize = 11.sp,
                            color = Color.Black,
                            lineHeight = 16.sp
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Bottom
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Default.QrCodeScanner, contentDescription = "QR Validation Code", modifier = Modifier.size(54.dp))
                                Text("Scan Validasi E-Office", fontSize = 8.sp, color = Color.Gray)
                            }

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("Kedondong, 2026-05-24\nKepala KUA Kecamatan,", fontSize = 9.sp, textAlign = TextAlign.Center)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = s.signingAuthority,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = EmeraldGreenPrimary,
                                    textAlign = TextAlign.Center
                                )
                                Text("NIP: 196901051996021003", fontSize = 8.sp)
                            }
                        }
                    }
                }
            )
        }
    }
}
