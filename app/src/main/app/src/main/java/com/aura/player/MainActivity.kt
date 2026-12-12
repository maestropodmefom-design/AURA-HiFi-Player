
package com.aura.player

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat

class MainActivity : ComponentActivity() {

    private val permissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val permission = if (Build.VERSION.SDK_INT >= 33)
            Manifest.permission.READ_MEDIA_AUDIO
        else
            Manifest.permission.READ_EXTERNAL_STORAGE

        if (ContextCompat.checkSelfPermission(
                this, permission
            ) != PackageManager.PERMISSION_GRANTED) {
            permissionLauncher.launch(permission)
        }

        setContent {
            AuraScreen()
        }
    }
}

private val bg = Color(0xFF09090F)
private val panel = Color(0xFF191824)
private val purple = Color(0xFFB58AFF)

@Composable
fun AuraScreen() {
    var playing by remember { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = darkColorScheme(primary = purple)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(bg)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    "AURA",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Icon(
                    Icons.Default.GraphicEq,
                    contentDescription = "Audio",
                    tint = purple
                )
            }

            Spacer(Modifier.height(40.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .background(panel, RoundedCornerShape(28.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Album,
                    contentDescription = "Album",
                    tint = purple,
                    modifier = Modifier.size(130.dp)
                )
            }

            Spacer(Modifier.height(30.dp))

            Text(
                "AURA Hi-Fi",
                color = Color.White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "Твоя музыка. Твой звук.",
                color = Color.Gray
            )

            Spacer(Modifier.height(35.dp))

            LinearProgressIndicator(
                progress = { 0f },
                modifier = Modifier.fillMaxWidth(),
                color = purple,
                trackColor = panel
            )

            Spacer(Modifier.height(25.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {}) {
                    Icon(
                        Icons.Default.SkipPrevious,
                        null,
                        tint = Color.White
                    )
                }

                FilledIconButton(
                    onClick = { playing = !playing },
                    modifier = Modifier.size(70.dp),
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = purple
                    )
                ) {
                    Icon(
                        if (playing) Icons.Default.Pause
                        else Icons.Default.PlayArrow,
                        null,
                        tint = bg,
                        modifier = Modifier.size(38.dp)
                    )
                }

                IconButton(onClick = {}) {
                    Icon(
                        Icons.Default.SkipNext,
                        null,
                        tint = Color.White
                    )
                }
            }

            Spacer(Modifier.weight(1f))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(panel, RoundedCornerShape(22.dp))
                    .padding(18.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Icon(Icons.Default.MusicNote, null, tint = purple)
                Icon(Icons.Default.FavoriteBorder, null, tint = Color.White)
                Icon(Icons.Default.Folder, null, tint = Color.White)
                Icon(Icons.Default.Tune, null, tint = Color.White)
            }
        }
    }
}
