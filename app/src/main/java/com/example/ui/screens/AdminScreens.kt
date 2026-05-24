package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PenyuluhAgamaScreen(viewModel: KuaViewModel) {
    val kegiatanList by viewModel.allKegiatanPenyuluh.collectAsState()
    val user by viewModel.currentUser.collectAsState()

    var showForm by remember { mutableStateOf(false) }

    // form inputs
    var programTitle by remember { mutableStateOf("") }
    var programDate by remember { mutableStateOf("") }
    var programLoc by remember { mutableStateOf("") }
    var creditPoint by remember { mutableStateOf("10") }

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
                text = "Modul Penyuluh Agama KUA",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = EmeraldGreenPrimary,
                modifier = Modifier.weight(1f)
            )

            if (user?.role == "Penyuluh Agama" && !showForm) {
                Button(
                    onClick = { showForm = true },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Penyuluh")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Catat Kegiatan", fontSize = 11.sp)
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
                    Text("Input Laporan Kegiatan Penyuluhan", fontWeight = FontWeight.Bold, color = EmeraldGreenPrimary)
                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = programTitle, onValueChange = { programTitle = it },
                        label = { Text("Judul Pengajian / Penyuluhan") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = programDate, onValueChange = { programDate = it },
                        label = { Text("Tanggal Penyuluhan") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = programLoc, onValueChange = { programLoc = it },
                        label = { Text("Lokasi (Majelis Taklim / Desa)") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = creditPoint, onValueChange = { creditPoint = it },
                        label = { Text("Poin SKP Usulan (Contoh: 15)") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            viewModel.tambahPenyuluhKegiatan(
                                programTitle, programDate, programLoc, creditPoint.toIntOrNull() ?: 10
                            )
                            showForm = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Kirim Laporan SKP Bulanan", color = Color.White)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // List activities
        kegiatanList.forEach { kegiatan ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = kegiatan.judulPenyuluhan,
                                fontWeight = FontWeight.Bold,
                                color = EmeraldGreenPrimary,
                                fontSize = 14.sp
                            )
                            Text(
                                text = "Penyuluh: ${kegiatan.namaPenyuluh}",
                                fontSize = 11.sp,
                                color = Color.Gray
                            )
                        }

                        // Status SKP
                        Box(
                            modifier = Modifier
                                .background(
                                    color = if (kegiatan.statusPersetujuan) Color(0xFFE8F5E9) else Color(0xFFFFF3E0),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(vertical = 4.dp, horizontal = 10.dp)
                        ) {
                            Text(
                                text = if (kegiatan.statusPersetujuan) "SKP Disetujui" else "Diproses KUA",
                                fontSize = 10.sp,
                                color = if (kegiatan.statusPersetujuan) Color(0xFF2E7D32) else Color(0xFFEF6C00),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "📅 Tanggal: ${kegiatan.tanggalPenyuluhan} | 📍 Tempat: ${kegiatan.lokasiPenyuluhan}", fontSize = 12.sp, color = Color.DarkGray)
                    Text(text = "📈 Usulan SKP Point: ${kegiatan.skpPoint} Poin", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = ElegantGold)

                    if (!kegiatan.statusPersetujuan && (user?.role == "Kepala KUA" || user?.role == "Admin")) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(
                            onClick = { viewModel.setujuiSkpKegiatan(kegiatan) },
                            colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.height(34.dp)
                        ) {
                            Text("Setujui Laporan SKP", fontSize = 11.sp)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArsipDigitalScreen(viewModel: KuaViewModel) {
    val filterArsip by viewModel.filteredArsip.collectAsState()
    val searchQuery by viewModel.searchQueryArsip.collectAsState()
    val user by viewModel.currentUser.collectAsState()

    var showForm by remember { mutableStateOf(false) }

    // variables upload
    var docName by remember { mutableStateOf("") }
    var selectedKategori by remember { mutableStateOf("Pernikahan") }
    var docFormat by remember { mutableStateOf("PDF") }
    var docSize by remember { mutableStateOf("1.2 MB") }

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
                text = "Modul Arsip Digital KUA",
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
                    Icon(Icons.Default.UploadFile, contentDescription = "Add")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Arsipkan Berkas", fontSize = 11.sp)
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

        // Search Bar (Fulfills fast search specs)
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { viewModel.filterArsipQuery(it) },
            label = { Text("Cari Arsip (Contoh: Laporan, Wakaf)") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Cari") },
            modifier = Modifier.fillMaxWidth().testTag("arsip_search"),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (showForm) {
            ElegantIslamicCard {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Arsipkan Berkas Digital Baru", fontWeight = FontWeight.Bold, color = EmeraldGreenPrimary)
                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = docName, onValueChange = { docName = it },
                        label = { Text("Nama Dokumen Arsip") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )

                    Text("Kategori Arsip", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = ElegantGold, modifier = Modifier.padding(top = 8.dp))
                    val categories = listOf("Pernikahan", "Wakaf", "Bimbingan", "Surat", "Laporan")
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(vertical = 4.dp)
                    ) {
                        categories.forEach { cat ->
                            FilterChip(
                                selected = selectedKategori == cat,
                                onClick = { selectedKategori = cat },
                                label = { Text(cat, fontSize = 10.sp) },
                                modifier = Modifier.padding(horizontal = 4.dp)
                            )
                        }
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = docFormat, onValueChange = { docFormat = it },
                            label = { Text("Format") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = docSize, onValueChange = { docSize = it },
                            label = { Text("Ukuran") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            viewModel.tambahArsipDigital(docName, selectedKategori, docFormat, docSize)
                            showForm = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Simpan Ke Cloud Arsip KUA", color = Color.White)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // List files of archive
        filterArsip.forEach { file ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(EmeraldGreenPrimary.copy(alpha = 0.1f), RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.FilePresent, contentDescription = "File icon", tint = EmeraldGreenPrimary)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = file.namaDoc, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Text(text = "Kategori: ${file.kategoriArsip} | Format: ${file.formatFile} | Selesai Unggah: ${file.tanggalUnggah}", fontSize = 11.sp, color = Color.Gray)
                    }
                    Text(text = file.ukuranFile, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = ElegantGold)
                }
            }
        }
    }
}

@Composable
fun WakafZakatScreen(viewModel: KuaViewModel) {
    val lists by viewModel.allWakafZakat.collectAsState()
    val user by viewModel.currentUser.collectAsState()

    var showForm by remember { mutableStateOf(false) }

    var dType by remember { mutableStateOf("Wakaf") }
    var dDonatur by remember { mutableStateOf("") }
    var dNazhir by remember { mutableStateOf("") }
    var dDetail by remember { mutableStateOf("") }
    var dLoc by remember { mutableStateOf("") }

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
                text = "Modul Rekap Wakaf & Zakat",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = EmeraldGreenPrimary,
                modifier = Modifier.weight(1f)
            )

            if (!showForm && (user?.role == "Admin" || user?.role == "Operator" || user?.role == "Kepala KUA" || user?.role == "Masyarakat")) {
                Button(
                    onClick = { showForm = true },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Donasi / Wakaf", fontSize = 11.sp)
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
                    Text("Pencatatan Ikrar Wakaf / Sedekah Zakat", fontWeight = FontWeight.Bold, color = EmeraldGreenPrimary)
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(modifier = Modifier.fillMaxWidth()) {
                        Button(
                            onClick = { dType = "Wakaf" },
                            colors = ButtonDefaults.buttonColors(containerColor = if (dType == "Wakaf") EmeraldGreenPrimary else Color.LightGray),
                            modifier = Modifier.weight(1f).padding(end = 4.dp)
                        ) {
                            Text("Wakaf Tanah", color = if (dType == "Wakaf") Color.White else Color.Black)
                        }
                        Button(
                            onClick = { dType = "Zakat" },
                            colors = ButtonDefaults.buttonColors(containerColor = if (dType == "Zakat") EmeraldGreenPrimary else Color.LightGray),
                            modifier = Modifier.weight(1f).padding(start = 4.dp)
                        ) {
                            Text("Dana Zakat", color = if (dType == "Zakat") Color.White else Color.Black)
                        }
                    }

                    OutlinedTextField(
                        value = dDonatur, onValueChange = { dDonatur = it },
                        label = { Text(if (dType == "Wakaf") "Nama Wakif (Pemberi)" else "Nama Muzakki (Wajib Zakat)") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )

                    if (dType == "Wakaf") {
                        OutlinedTextField(
                            value = dNazhir, onValueChange = { dNazhir = it },
                            label = { Text("Nama Pengelola (Nazhir)") },
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = dLoc, onValueChange = { dLoc = it },
                            label = { Text("Lokasi Bidang Tanah Wakaf") },
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            singleLine = true
                        )
                    }

                    OutlinedTextField(
                        value = dDetail, onValueChange = { dDetail = it },
                        label = { Text(if (dType == "Wakaf") "Luas & Objek Peruntukan" else "Detail Donasi (Contoh: Zakat Fitrah Rp150.000)") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            viewModel.tambahWakafZakat(dType, dDonatur, dNazhir, dDetail, dLoc)
                            showForm = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Simpan Rekap Pelayanan", color = Color.White)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // list entries
        lists.forEach { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (item.tipe == "Wakaf") Icons.Default.Landscape else Icons.Default.MonetizationOn,
                            contentDescription = "Tipe",
                            tint = EmeraldGreenPrimary,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = item.nomorSeri() ?: item.namaDonaturOrWakif, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text(text = "Jenis Layanan: ${item.tipe}", fontSize = 11.sp, color = Color.Gray)
                        }

                        // Badge status sertifikat
                        val isDone = item.statusSertifikat.contains("Selesai") || item.statusSertifikat.contains("Sertifikat Terbit")
                        Box(
                            modifier = Modifier
                                .background(
                                    color = if (isDone) Color(0xFFE8F5E9) else Color(0xFFFFF3E0),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(vertical = 4.dp, horizontal = 10.dp)
                        ) {
                            Text(
                                text = item.statusSertifikat,
                                fontSize = 10.sp,
                                color = if (isDone) Color(0xFF2E7D32) else Color(0xFFEF6C00),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "Keterangan: ${item.detailObjek}", fontSize = 12.sp, color = Color.DarkGray)
                    if (item.tipe == "Wakaf") {
                        Text(text = "📍 Lokasi: ${item.lokasiTanah} | Pengelola: ${item.namaNazhir}", fontSize = 11.sp, color = Color.Gray)
                    }
                }
            }
        }
    }
}

// Inline extension
fun WakafZakat.nomorSeri(): String? {
    return if (this.tipe == "Wakaf") "Akta Ikrar Wakaf (AIW) - ${this.namaDonaturOrWakif}" else null
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PengaduanScreen(viewModel: KuaViewModel) {
    val pengaduanList by viewModel.allPengaduan.collectAsState()
    val user by viewModel.currentUser.collectAsState()
    val coroutineScope = rememberCoroutineScope()

    var showForm by remember { mutableStateOf(false) }

    // track state
    var tracksCodeText by remember { mutableStateOf("") }
    var findTrackedAduan by remember { mutableStateOf<Pengaduan?>(null) }

    // create aduan states
    var repName by remember { mutableStateOf("") }
    var repEmail by remember { mutableStateOf("") }
    var repContent by remember { mutableStateOf("") }

    // admin reply states
    var activeReplyAduan by remember { mutableStateOf<Pengaduan?>(null) }
    var adminTanggapan by remember { mutableStateOf("") }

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
                text = "Modul Pengaduan Online",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = EmeraldGreenPrimary,
                modifier = Modifier.weight(1f)
            )

            if (!showForm && user?.role == "Masyarakat") {
                Button(
                    onClick = { showForm = true },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Tulis Aduan", fontSize = 11.sp)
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

        // Tracking lookup field (Fulfills tracking specs)
        OutlinedTextField(
            value = tracksCodeText,
            onValueChange = { tracksCodeText = it },
            label = { Text("Masukkan Kode Tracking Aduan (Contoh: ADU-872)") },
            trailingIcon = {
                IconButton(onClick = {
                    coroutineScope.launch {
                        val adu = viewModel.allPengaduan.value.firstOrNull { it.trackingCode.contains(tracksCodeText, ignoreCase = true) }
                        findTrackedAduan = adu
                    }
                }) {
                    Icon(Icons.Default.Search, contentDescription = "Track")
                }
            },
            modifier = Modifier.fillMaxWidth().testTag("tracking_aduan_input"),
            singleLine = true
        )

        findTrackedAduan?.let { tracked ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .border(1.dp, ElegantGold, RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFDFBF7))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(text = "Hasil Pencarian Status Tracking ADUAN", fontWeight = FontWeight.Bold, color = EmeraldGreenPrimary, fontSize = 12.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "Kode: ${tracked.trackingCode} | Tanggal: ${tracked.tanggalAduan}", fontSize = 11.sp, color = Color.Gray)
                    Text(text = "Status Aduan: ${tracked.statusTracking}", fontWeight = FontWeight.Bold, color = ElegantGold, fontSize = 13.sp)
                    Text(text = "Pengadu: ${tracked.namaPengadu} (${tracked.email})", fontSize = 12.sp)
                    Text(text = "Aduan: \"${tracked.isiAduan}\"", fontSize = 12.sp, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic, modifier = Modifier.padding(vertical = 4.dp))

                    if (tracked.balasanAdmin.isNotEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color.White)
                                .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
                                .padding(8.dp)
                        ) {
                            Text(text = "Tanggapan Admin:\n${tracked.balasanAdmin}", fontSize = 11.sp, color = EmeraldGreenPrimary)
                        }
                    } else {
                        Text(text = "Belum ditanggapi Admin.", fontSize = 11.sp, color = Color.Gray)
                    }

                    TextButton(onClick = { findTrackedAduan = null }, modifier = Modifier.align(Alignment.End)) {
                        Text("Tutup", color = Color.Gray)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (showForm) {
            ElegantIslamicCard {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Tulis Aduan Baru", fontWeight = FontWeight.Bold, color = EmeraldGreenPrimary)
                    Spacer(modifier = Modifier.height(6.dp))

                    OutlinedTextField(
                        value = repName, onValueChange = { repName = it },
                        label = { Text("Nama Pengadu") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = repEmail, onValueChange = { repEmail = it },
                        label = { Text("Email (Tembusan Notifikasi)") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = repContent, onValueChange = { repContent = it },
                        label = { Text("Keterangan Masalah Pelayanan") },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        maxLines = 4
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            viewModel.kirimPengaduan(repName, repEmail, repContent)
                            showForm = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Kirim Aduan & Ambil Kode Tracking", color = Color.White)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // List complaints for admins
        if (user?.role == "Admin" || user?.role == "Operator" || user?.role == "Kepala KUA") {
            Text(text = "Daftar Pengaduan Masuk (Portal Administrator)", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color.Black)

            pengaduanList.forEach { p ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Text(text = p.trackingCode, fontWeight = FontWeight.Bold, color = EmeraldGreenPrimary)
                            Spacer(modifier = Modifier.weight(1f))
                            Box(
                                modifier = Modifier
                                    .background(Color(0xFFFFF3E0), RoundedCornerShape(8.dp))
                                    .padding(vertical = 4.dp, horizontal = 10.dp)
                            ) {
                                Text(text = p.statusTracking, color = Color(0xFFEF6C00), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        Text(text = "Pengadu: ${p.namaPengadu} (${p.email})", fontSize = 11.sp, color = Color.Gray)
                        Text(text = p.isiAduan, fontSize = 12.sp, modifier = Modifier.padding(vertical = 4.dp))

                        if (p.balasanAdmin.isNotEmpty()) {
                            Text(text = "Tanggapan: ${p.balasanAdmin}", fontSize = 11.sp, color = EmeraldGreenPrimary)
                        } else {
                            Button(
                                onClick = { activeReplyAduan = p },
                                colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.height(34.dp).padding(top = 8.dp)
                            ) {
                                Text("Jawab Aduan", fontSize = 10.sp)
                            }
                        }
                    }
                }
            }
        }

        activeReplyAduan?.let { r ->
            AlertDialog(
                onDismissRequest = { activeReplyAduan = null },
                confirmButton = {
                    Button(
                        onClick = {
                            viewModel.beriTanggapanAduan(r, adminTanggapan, "Selesai")
                            activeReplyAduan = null
                            adminTanggapan = ""
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary)
                    ) {
                        Text("Kirim Tanggapan", color = Color.White)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { activeReplyAduan = null }) {
                        Text("Batal")
                    }
                },
                title = { Text("Beri Tanggapan Pengaduan [${r.trackingCode}]") },
                text = {
                    OutlinedTextField(
                        value = adminTanggapan, onValueChange = { adminTanggapan = it },
                        label = { Text("Tanggapan Solusi Layanan") },
                        modifier = Modifier.fillMaxWidth(),
                        maxLines = 4
                    )
                }
            )
        }
    }
}

@Composable
fun AiAssistantScreen(viewModel: KuaViewModel) {
    val chatMessages by viewModel.chatMessages.collectAsState()
    val isAiLoading by viewModel.isAiLoading.collectAsState()

    var chatText by remember { mutableStateOf("") }
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF1F6F3))
            .padding(16.dp)
    ) {
        Text(
            text = "AI Assistant KUA Kedondong",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = EmeraldGreenPrimary,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = "Asisten virtual pintar bertenaga Gemini AI untuk membantu kelengkapan berkas administrasi dan informasi KUA.",
            fontSize = 11.sp,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Recommended Questions Widgets
        Text(
            text = "Pertanyaan Sering Ditanyakan (FAQ):",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = ElegantGold,
            modifier = Modifier.padding(bottom = 6.dp)
        )

        val promptsList = listOf(
            "Suami: Apa saja syarat pendaftaran nikah?",
            "Biaya: Berapa biaya nikah di luar kantor?",
            "Fisik: Dokumen apa yang wajib dibawa?",
            "Binwin: Sertifikat bimbingan apa otomatis?"
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            promptsList.forEach { pr ->
                AssistChip(
                    onClick = {
                        val textAndri = pr.substringAfter(": ")
                        viewModel.sendMessageToAI(textAndri)
                    },
                    label = { Text(pr, fontSize = 10.sp) },
                    modifier = Modifier.testTag("ai_faq_chip")
                )
            }
        }

        // Chat conversation log list scroll
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .border(1.dp, Color.LightGray, RoundedCornerShape(12.dp))
                .background(Color.White)
                .padding(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                chatMessages.forEach { msg ->
                    val isU = msg.isUser
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = if (isU) Arrangement.End else Arrangement.Start
                    ) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth(0.85f)
                                .padding(horizontal = 4.dp),
                            shape = RoundedCornerShape(
                                topStart = 12.dp,
                                topEnd = 12.dp,
                                bottomStart = if (isU) 12.dp else 0.dp,
                                bottomEnd = if (isU) 0.dp else 12.dp
                            ),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isU) EmeraldGreenPrimary else Color(0xFFE8F5E9)
                            )
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = if (isU) "Anda (Catin)" else "Asisten Pintar SIKUA",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp,
                                    color = if (isU) ElegantGold else EmeraldGreenPrimary
                                )
                                Text(
                                    text = msg.message,
                                    fontSize = 12.sp,
                                    color = if (isU) Color.White else Color.Black,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }
                        }
                    }
                }

                // AI Processing visual loading indicator
                AnimatedVisibility(visible = isAiLoading) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(6.dp),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        CircularProgressIndicator(
                            color = EmeraldGreenPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Kecerdasan Buatan sedang merespon...", fontSize = 11.sp, color = Color.Gray)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // TextInput board
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = chatText,
                onValueChange = { chatText = it },
                label = { Text("Ketik pesan konsultasi KUA...") },
                modifier = Modifier.weight(1f).testTag("chat_input"),
                singleLine = true
            )
            Spacer(modifier = Modifier.width(8.dp))
            IconButton(
                onClick = {
                    viewModel.sendMessageToAI(chatText)
                    chatText = ""
                },
                modifier = Modifier
                    .background(EmeraldGreenPrimary, RoundedCornerShape(24.dp))
                    .testTag("chat_send_btn")
            ) {
                Icon(Icons.Default.Send, contentDescription = "Kirim", tint = Color.White)
            }
        }
    }
}
