package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.EmeraldGreenPrimary
import com.example.ui.theme.ElegantGold

@Composable
fun KuaHeader(
    modifier: Modifier = Modifier,
    title: String = "Sistem Informasi KUA Kecamatan Kedondong",
    subtitle: String = "Kantor Urusan Agama Kecamatan Kedondong, Pesawaran, Lampung"
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(EmeraldGreenPrimary, Color(0xFF024625))
                )
            )
            .padding(horizontal = 20.dp, vertical = 24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Elegant Gold Callout Moon & Star Pattern
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.padding(bottom = 8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Islamic Sign",
                    tint = ElegantGold,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "بِسْمِ اللَّهِ الرَّحْمَنِ الرَّحِيمِ",
                    color = ElegantGold,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Islamic Sign",
                    tint = ElegantGold,
                    modifier = Modifier.size(16.dp)
                )
            }

            Text(
                text = title,
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 4.dp).testTag("header_title")
            )

            Text(
                text = subtitle,
                color = ElegantGold,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun IslamicDivider(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .height(1.dp)
                .background(Brush.horizontalGradient(listOf(Color.Transparent, ElegantGold)))
        )
        Icon(
            imageVector = Icons.Default.Star,
            contentDescription = "Star",
            tint = ElegantGold,
            modifier = Modifier
                .size(14.dp)
                .padding(horizontal = 4.dp)
        )
        Box(
            modifier = Modifier
                .weight(1f)
                .height(1.dp)
                .background(Brush.horizontalGradient(listOf(ElegantGold, Color.Transparent)))
        )
    }
}

@Composable
fun StatWidget(
    title: String,
    value: String,
    icon: @Composable () -> Unit,
    color: Color = EmeraldGreenPrimary,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, ElegantGold.copy(alpha = 0.3f), RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(color.copy(alpha = 0.12f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                icon()
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
fun ElegantIslamicCard(
    modifier: Modifier = Modifier,
    borderWidth: Dp = 1.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(borderWidth, ElegantGold.copy(alpha = 0.4f), RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        content = content
    )
}

@Composable
fun ServiceCountChart(
    monthlyStats: List<Pair<String, Int>>,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = "Grafik Layanan Pernikahan Bulanan (2026)",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = EmeraldGreenPrimary,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            val maxVal = monthlyStats.maxOfOrNull { it.second } ?: 1
            monthlyStats.forEach { (month, count) ->
                val ratio = count.toFloat() / maxVal
                val animatedHeight by animateFloatAsState(
                    targetValue = ratio,
                    animationSpec = tween(durationMillis = 1000)
                )

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = count.toString(),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxHeight(0.85f * animatedHeight)
                            .width(20.dp)
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(ElegantGold, EmeraldGreenPrimary)
                                ),
                                RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp)
                            )
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = month,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }
            }
        }
    }
}

@Composable
fun SimulatedMapView(
    alamat: String = "Kecamatan Kedondong, Kabupaten Pesawaran, Lampung",
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(150.dp)
            .border(1.dp, ElegantGold.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
            .background(Color(0xFFE5E4E2)),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val canvasWidth = size.width
            val canvasHeight = size.height

            // Render a map design
            drawLine(
                color = Color.White,
                start = Offset(0f, canvasHeight * 0.3f),
                end = Offset(canvasWidth, canvasHeight * 0.3f),
                strokeWidth = 12f
            )
            drawLine(
                color = Color.White,
                start = Offset(canvasWidth * 0.4f, 0f),
                end = Offset(canvasWidth * 0.4f, canvasHeight),
                strokeWidth = 12f
            )
            drawLine(
                color = Color.White,
                start = Offset(0f, canvasHeight * 0.7f),
                end = Offset(canvasWidth, canvasHeight * 0.5f),
                strokeWidth = 8f
            )

            // Draw a Pin
            drawCircle(
                color = EmeraldGreenPrimary,
                radius = 20f,
                center = Offset(canvasWidth * 0.4f, canvasHeight * 0.4f)
            )
            drawCircle(
                color = ElegantGold,
                radius = 10f,
                center = Offset(canvasWidth * 0.4f, canvasHeight * 0.4f)
            )
            
            // Draw ring around pin
            drawCircle(
                color = EmeraldGreenPrimary,
                radius = 35f,
                center = Offset(canvasWidth * 0.4f, canvasHeight * 0.4f),
                style = Stroke(width = 4f)
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color.Black.copy(alpha = 0.65f))
                .padding(6.dp)
        ) {
            Text(
                text = "📍 $alamat (Klik untuk buka Google Maps)",
                color = Color.White,
                fontSize = 11.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
