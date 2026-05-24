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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.KuaViewModel
import com.example.ui.components.KuaHeader
import com.example.ui.components.IslamicDivider
import com.example.ui.components.SimulatedMapView
import com.example.ui.theme.EmeraldGreenPrimary
import com.example.ui.theme.ElegantGold

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomepageScreen(
    viewModel: KuaViewModel,
    onNavigateToLogin: () -> Unit
) {
    val beritaList by viewModel.allBerita.collectAsState()
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .background(Color(0xFFF5F9F6))
    ) {
        KuaHeader()

        // Hero Banner Section
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFF02361D), EmeraldGreenPrimary)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Layanan Digital KUA Kedondong",
                    color = ElegantGold,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Melayani Dengan Ikhlas & Profesional",
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Light,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
                )

                Button(
                    onClick = onNavigateToLogin,
                    colors = ButtonDefaults.buttonColors(containerColor = ElegantGold),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.testTag("login_portal_btn")
                ) {
                    Icon(
                        imageVector = Icons.Default.Login,
                        contentDescription = "Login",
                        tint = Color.Black,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Masuk Portal Layanan (SIKUA)",
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
        }

        // Welcome / Sambutan Section
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .background(EmeraldGreenPrimary.copy(alpha = 0.1f), RoundedCornerShape(30.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.SupervisedUserCircle,
                        contentDescription = "Kepala KUA Logo",
                        tint = EmeraldGreenPrimary,
                        modifier = Modifier.size(36.dp)
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = "Sambutan Kepala KUA",
                        fontWeight = FontWeight.Bold,
                        color = EmeraldGreenPrimary,
                        fontSize = 15.sp
                    )
                    Text(
                        text = "Drs. H. M. Solihin, M.Sy.",
                        fontWeight = FontWeight.SemiBold,
                        color = ElegantGold,
                        fontSize = 12.sp
                    )
                    Text(
                        text = "\"Selamat datang di aplikasi Sistem Informasi KUA Kedondong. Kami berkomitmen memberikan layanan nikah online, bimbingan keluarga sakina, dan arsip digital secara transparan, akuntabel, dan bebas pungli.\"",
                        fontSize = 11.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }

        // Alur Pendaftaran Nikah Section
        Text(
            text = "Alur Layanan Pendaftaran Nikah Online",
            fontWeight = FontWeight.Bold,
            color = EmeraldGreenPrimary,
            fontSize = 16.sp,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )

        val alurStep = listOf(
            Triple("1", "Daftar Akun SIKUA", "Masyarakat melakukan registrasi mandiri dan validasi OTP."),
            Triple("2", "Form & Unggah Berkas", "Mengisi data catin pria/wanita, wali, lokasi, serta berkas digital N1-N4."),
            Triple("3", "Pemeriksaan Admin", "Operator memvalidasi berkas dan menugaskan Penghulu."),
            Triple("4", "Verifikasi Fisik", "Hadir di KUA memverifikasi berkas asli 10 hari sebelum hari H."),
            Triple("5", "Akad & Buku Nikah", "Akad nikah selesai, buku nikah dan kartu nikah diterbitkan.")
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            alurStep.forEach { (step, judul, desc) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .background(EmeraldGreenPrimary, RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = step, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = judul, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color.Black)
                        Text(text = desc, fontSize = 11.sp, color = Color.Gray)
                    }
                }
            }
        }

        IslamicDivider(modifier = Modifier.padding(vertical = 12.dp))

        // Berita & Pengumuman KUA Section
        Text(
            text = "Berita & Pengumuman Terbaru",
            fontWeight = FontWeight.Bold,
            color = EmeraldGreenPrimary,
            fontSize = 16.sp,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )

        if (beritaList.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Belum ada berita.", color = Color.Gray, fontSize = 12.sp)
            }
        } else {
            beritaList.forEach { berita ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = if (berita.kategori == "Pengumuman") Icons.Default.Campaign else Icons.Default.Article,
                                contentDescription = "Kategori",
                                tint = if (berita.kategori == "Pengumuman") ElegantGold else EmeraldGreenPrimary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = berita.kategori,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (berita.kategori == "Pengumuman") ElegantGold else EmeraldGreenPrimary
                            )
                            Spacer(modifier = Modifier.weight(1f))
                            Text(
                                text = berita.tanggalTerbit,
                                fontSize = 10.sp,
                                color = Color.Gray
                            )
                        }
                        Text(
                            text = berita.judul,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = Color.Black,
                            modifier = Modifier.padding(top = 4.dp, bottom = 4.dp)
                        )
                        Text(
                            text = berita.ringkasan,
                            fontSize = 11.sp,
                            color = Color.DarkGray
                        )
                    }
                }
            }
        }

        // Kantor & Kontak Section
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Lokasi & Kontak Kantor",
                    fontWeight = FontWeight.Bold,
                    color = EmeraldGreenPrimary,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = "🏢 Alamat: Jl. Raya Kedondong, Kecamatan Kedondong, Kabupaten Pesawaran, Lampung 35371",
                    fontSize = 11.sp,
                    color = Color.DarkGray
                )
                Text(
                    text = "✉️ Email: kua.kedondong@kemenag.go.id",
                    fontSize = 11.sp,
                    color = Color.DarkGray,
                    modifier = Modifier.padding(top = 3.dp)
                )
                Text(
                    text = "📞 WhatsApp Gateway: 0812-3456-7890",
                    fontSize = 11.sp,
                    color = Color.DarkGray,
                    modifier = Modifier.padding(top = 3.dp, bottom = 12.dp)
                )

                SimulatedMapView()
            }
        }

        // Footer Statement
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(EmeraldGreenPrimary)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "KUA Kecamatan Kedondong — Melayani Dengan Ikhlas\nKantor Urusan Agama, Kabupaten Pesawaran, Lampung",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 10.sp,
                textAlign = TextAlign.Center,
                lineHeight = 14.sp
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun LoginScreen(
    viewModel: KuaViewModel,
    onBack: () -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var emailReset by remember { mutableStateOf("") }
    var isForgotPassword by remember { mutableStateOf(false) }

    val loginError by viewModel.loginError.collectAsState()
    val otpState by viewModel.otpState.collectAsState()

    // Registration states
    var isRegistering by remember { mutableStateOf(false) }
    var regNik by remember { mutableStateOf("") }
    var regNama by remember { mutableStateOf("") }
    var regAlamat by remember { mutableStateOf("") }
    var regHp by remember { mutableStateOf("") }
    var regUsername by remember { mutableStateOf("") }
    var regEmail by remember { mutableStateOf("") }
    var regPass by remember { mutableStateOf("") }

    // OTP states
    var otpCode by remember { mutableStateOf("") }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .background(Color(0xFFF0F5F2))
    ) {
        KuaHeader(
            title = "Akses Portal SIKUA",
            subtitle = "Sistem Informasi KUA Kecamatan Kedondong"
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {

                // Simulated Fast Login Selector (Fulfills multirole prototype guidelines)
                Text(
                    text = "⚡ Simulasi Login Cepat (Pilih Role):",
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = ElegantGold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                val simulatedRoles = listOf("Masyarakat", "Operator", "Penghulu", "Penyuluh Agama", "Kepala KUA", "Admin")

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    simulatedRoles.forEach { role ->
                        AssistChip(
                            onClick = { viewModel.loginWithSelectedRole(role) },
                            label = { Text(role, fontSize = 10.sp, fontWeight = FontWeight.Bold) },
                            colors = AssistChipDefaults.assistChipColors(
                                labelColor = EmeraldGreenPrimary
                            ),
                            modifier = Modifier.testTag("fast_login_${role.lowercase().replace(" ", "_")}")
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (otpState != null) {
                    // OTP Verification screen
                    Text(
                        text = "Verifikasi Kode OTP",
                        fontWeight = FontWeight.Bold,
                        color = EmeraldGreenPrimary,
                        fontSize = 16.sp
                    )
                    Text(
                        text = "Kode OTP simulasi telah dikirim ke email Anda. Masukkan kode: $otpState untuk aktivasi.",
                        fontSize = 12.sp,
                        color = Color.DarkGray,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    OutlinedTextField(
                        value = otpCode,
                        onValueChange = { otpCode = it },
                        label = { Text("Kode OTP") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("otp_input"),
                        singleLine = true
                    )

                    loginError?.let {
                        Text(text = it, color = Color.Red, fontSize = 12.sp, modifier = Modifier.padding(top = 4.dp))
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = { viewModel.verifyOtp(otpCode) },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("otp_verify_btn")
                    ) {
                        Text("Verifikasi OTP", color = Color.White)
                    }
                } else if (isForgotPassword) {
                    // Forgot Password segment
                    Text(
                        text = "Reset Password Akun",
                        fontWeight = FontWeight.Bold,
                        color = EmeraldGreenPrimary,
                        fontSize = 16.sp
                    )
                    Text(
                        text = "Tuliskan alamat email Anda untuk instruksi pemulihan sandi.",
                        fontSize = 12.sp,
                        color = Color.DarkGray,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    OutlinedTextField(
                        value = emailReset,
                        onValueChange = { emailReset = it },
                        label = { Text("Email Anda") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    loginError?.let {
                        Text(text = it, color = Color.Red, fontSize = 12.sp, modifier = Modifier.padding(top = 4.dp))
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = { viewModel.resetPassword(emailReset) },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Kirim Email Pemulihan", color = Color.White)
                    }

                    TextButton(
                        onClick = { isForgotPassword = false },
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        Text("Kembali ke Login", color = EmeraldGreenPrimary)
                    }
                } else if (isRegistering) {
                    // Registration Screen
                    Text(
                        text = "Pendaftaran Akun Masyarakat (Catin)",
                        fontWeight = FontWeight.Bold,
                        color = EmeraldGreenPrimary,
                        fontSize = 15.sp,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    OutlinedTextField(
                        value = regNik,
                        onValueChange = { regNik = it },
                        label = { Text("Nomor Induk Kependudukan (NIK)") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .testTag("reg_nik_input"),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = regNama,
                        onValueChange = { regNama = it },
                        label = { Text("Nama Lengkap Sesuai KTP") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = regAlamat,
                        onValueChange = { regAlamat = it },
                        label = { Text("Alamat Tempat Tinggal") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        maxLines = 2
                    )
                    OutlinedTextField(
                        value = regHp,
                        onValueChange = { regHp = it },
                        label = { Text("Nomor HP (WhatsApp)") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = regUsername,
                        onValueChange = { regUsername = it },
                        label = { Text("Username login baru") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = regEmail,
                        onValueChange = { regEmail = it },
                        label = { Text("Alamat Email Aktif") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = regPass,
                        onValueChange = { regPass = it },
                        label = { Text("Password Akun") },
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        singleLine = true
                    )

                    loginError?.let {
                        Text(text = it, color = Color.Red, fontSize = 12.sp, modifier = Modifier.padding(top = 4.dp))
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            viewModel.registerMasyarakat(
                                regNik, regNama, regAlamat, regHp, regUsername, regEmail, regPass
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("reg_submit_btn")
                    ) {
                        Text("Daftar Akun Baru & Kirim OTP", color = Color.White)
                    }

                    TextButton(
                        onClick = { isRegistering = false },
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        Text("Sudah Punya Akun? Login Portal", color = EmeraldGreenPrimary)
                    }
                } else {
                    // Regular Login interface
                    Text(
                        text = "Login Anggota SIKUA",
                        fontWeight = FontWeight.Bold,
                        color = EmeraldGreenPrimary,
                        fontSize = 16.sp,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    OutlinedTextField(
                        value = username,
                        onValueChange = { username = it },
                        label = { Text("Username") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("login_username_input"),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Sandi") },
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("login_password_input"),
                        singleLine = true
                    )

                    loginError?.let {
                        Text(text = it, color = Color.Red, fontSize = 12.sp, modifier = Modifier.padding(top = 4.dp))
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        TextButton(onClick = { isForgotPassword = true }) {
                            Text("Lupa Sandi?", color = EmeraldGreenPrimary, fontSize = 12.sp)
                        }

                        TextButton(onClick = { isRegistering = true }) {
                            Text("Registrasi Masyarakat", color = EmeraldGreenPrimary, fontSize = 12.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = { viewModel.login(username, password) },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreenPrimary),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("login_submit_btn")
                    ) {
                        Text("Masuk Portal", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onBack,
            colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray),
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(bottom = 32.dp)
        ) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Kembali", tint = Color.Black)
            Spacer(modifier = Modifier.width(6.dp))
            Text("Kembali ke Beranda", color = Color.Black)
        }
    }
}
