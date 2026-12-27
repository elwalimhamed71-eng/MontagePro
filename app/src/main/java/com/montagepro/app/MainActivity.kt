package com.montagepro.app

import android.net.Uri
import android.os.Bundle
import android.widget.VideoView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView

private val Background = Color(0xFF101116)
private val Panel = Color(0xFF20232D)
private val Accent = Color(0xFF8B5CF6)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MontageHome()
        }
    }
}

@Composable
fun MontageHome() {
    var videoUri by remember { mutableStateOf<Uri?>(null) }

    val videoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        videoUri = uri
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Background,
            surface = Panel,
            primary = Accent
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(18.dp)
        ) {
            Text(
                text = "MontagePro",
                fontSize = 27.sp,
                color = Color.White
            )

            Text(
                text = "حرّر فيديوهاتك باحترافية",
                color = Color.LightGray,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(24.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Panel)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    if (videoUri != null) {
                        AndroidView(
                            factory = { context ->
                                VideoView(context).apply {
                                    setVideoURI(videoUri)
                                    setOnPreparedListener { it.isLooping = true }
                                    start()
                                }
                            },
                            update = { it.setVideoURI(videoUri) },
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Text(
                            text = "معاينة الفيديو ستظهر هنا",
                            color = Color.LightGray
                        )
                    }
                }
            }

            Spacer(Modifier.height(18.dp))

            Button(
                onClick = { videoPicker.launch("video/*") },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Accent
                )
            ) {
                Text("＋  اختر فيديو من هاتفك")
            }

            Spacer(Modifier.height(22.dp))

            Text("أدوات المونتاج", color = Color.White, fontSize = 19.sp)

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ToolCard("✂", "قص")
                ToolCard("♫", "موسيقى")
                ToolCard("T", "نص")
                ToolCard("◈", "فلاتر")
            }

            Spacer(Modifier.height(20.dp))

            Text(
                text = "المشروع الأول - النسخة 1.0",
                color = Color.Gray,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun ToolCard(icon: String, name: String) {
    Card(
        modifier = Modifier.weight(1f),
        colors = CardDefaults.cardColors(containerColor = Panel),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 17.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(icon, color = Accent, fontSize = 23.sp)
            Spacer(Modifier.height(6.dp))
            Text(name, color = Color.White, fontSize = 12.sp)
        }
    }
}
