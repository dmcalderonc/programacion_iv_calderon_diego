package com.ute.techdash.ui.media

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Forward10
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Replay10
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.compose.PlayerSurface
import androidx.media3.ui.compose.SURFACE_TYPE_SURFACE_VIEW
import kotlinx.coroutines.delay

// 📁 Nuevo archivo → ui/media/ReproductorVideoUrl.kt
@Composable
fun ReproductorVideoUrl(
    url:      String,
    modifier: Modifier = Modifier
) {
    val context        = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    // El reproductor se recrea si cambia la URL
    val reproductor = remember(url) {
        ExoPlayer.Builder(context).build().apply {
            val item = MediaItem.Builder()
                .setUri(url)
                .setMediaMetadata(
                    MediaMetadata.Builder()
                        .setTitle("Video en streaming")
                        .build()
                )
                .build()
            setMediaItem(item)
            prepare()
            playWhenReady = true
        }
    }

    // Liberar el reproductor cuando sale de la composición (o si cambia la URL)
    DisposableEffect(reproductor) {
        onDispose { reproductor.release() }
    }

    // Pausar/reanudar con el ciclo de vida
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> reproductor.play()
                Lifecycle.Event.ON_PAUSE  -> reproductor.pause()
                else -> {}
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    Box(modifier = modifier.background(Color.Black)) {
        PlayerSurface(
            player      = reproductor,
            surfaceType = SURFACE_TYPE_SURFACE_VIEW,
            modifier    = Modifier.fillMaxSize()
        )
        ControlesReproductor(reproductor = reproductor)

        // Estados especiales: error de reproducción y fin del video (siempre visibles)
        OverlayEstadoReproductor(reproductor = reproductor)
    }
}

/**
 * Muestra un mensaje + botón de reintento si ExoPlayer falla (URL caída, 403, sin red, etc.)
 * y un botón de "volver a reproducir" cuando el video termina.
 */
@Composable
private fun OverlayEstadoReproductor(reproductor: Player) {
    var error    by remember { mutableStateOf<PlaybackException?>(null) }
    var terminado by remember { mutableStateOf(false) }

    DisposableEffect(reproductor) {
        val listener = object : Player.Listener {
            override fun onPlayerError(e: PlaybackException) {
                error = e
            }
            override fun onPlaybackStateChanged(state: Int) {
                terminado = state == Player.STATE_ENDED
            }
            override fun onMediaItemTransition(mediaItem: androidx.media3.common.MediaItem?, reason: Int) {
                error     = null
                terminado = false
            }
        }
        // Estado inicial por si el error ocurrió antes de registrar el listener
        terminado = reproductor.playbackState == Player.STATE_ENDED
        reproductor.addListener(listener)
        onDispose { reproductor.removeListener(listener) }
    }

    val fallo = error
    when {
        fallo != null -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.85f)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.padding(24.dp)
                ) {
                    Icon(
                        Icons.Default.ErrorOutline,
                        contentDescription = null,
                        tint   = Color.White,
                        modifier = Modifier.size(48.dp)
                    )
                    Text(
                        "No se pudo reproducir el video",
                        color = Color.White,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        fallo.localizedMessage ?: "Error desconocido (código ${fallo.errorCode})",
                        color = Color.White.copy(alpha = 0.75f),
                        style = MaterialTheme.typography.bodySmall,
                        textAlign = TextAlign.Center,
                        maxLines  = 4,
                        overflow  = TextOverflow.Ellipsis
                    )
                    Button(onClick = {
                        error = null
                        reproductor.prepare()
                        reproductor.play()
                    }) {
                        Icon(Icons.Default.Replay, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.size(8.dp))
                        Text("Reintentar")
                    }
                }
            }
        }

        terminado -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.6f)),
                contentAlignment = Alignment.Center
            ) {
                Button(onClick = {
                    reproductor.seekTo(0)
                    reproductor.play()
                }) {
                    Icon(Icons.Default.Replay, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.size(8.dp))
                    Text("Volver a reproducir")
                }
            }
        }
    }
}

@Composable
fun ControlesReproductor(reproductor: Player) {
    var reproduciendo by remember { mutableStateOf(reproductor.isPlaying) }
    var progreso      by remember { mutableFloatStateOf(0f) }
    var buffering     by remember { mutableStateOf(false) }
    var duracion      by remember { mutableLongStateOf(0L) }
    var visible       by remember { mutableStateOf(true) }

    // Ocultar controles automáticamente tras 3 segundos de inactividad
    LaunchedEffect(visible) {
        if (visible) {
            delay(3_000)
            visible = false
        }
    }

    // Actualizar estado del reproductor
    LaunchedEffect(reproductor) {
        while (true) {
            reproduciendo = reproductor.isPlaying
            buffering     = reproductor.playbackState == Player.STATE_BUFFERING
            duracion      = reproductor.duration.coerceAtLeast(0)
            progreso      = if (duracion > 0)
                reproductor.currentPosition.toFloat() / duracion else 0f
            delay(500)
        }
    }

    // Listener para detectar eventos del reproductor
    DisposableEffect(reproductor) {
        val listener = object : Player.Listener {
            override fun onPlaybackStateChanged(state: Int) {
                buffering = state == Player.STATE_BUFFERING
            }
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                reproduciendo = isPlaying
            }
        }
        reproductor.addListener(listener)
        onDispose { reproductor.removeListener(listener) }
    }

    // Capa de controles — tap para mostrar/ocultar
    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable { visible = !visible }
    ) {
        // Spinner de buffering
        if (buffering) {
            CircularProgressIndicator(
                color    = Color.White,
                modifier = Modifier.align(Alignment.Center).size(48.dp)
            )
        }

        // Controles visibles
        AnimatedVisibility(
            visible  = visible,
            enter    = fadeIn(),
            exit     = fadeOut(),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))
                        )
                    )
                    .padding(16.dp)
            ) {
                // Barra de progreso interactiva
                Slider(
                    value         = progreso,
                    onValueChange = { valor ->
                        reproductor.seekTo((valor * duracion).toLong())
                    },
                    colors   = SliderDefaults.colors(
                        thumbColor       = Color.White,
                        activeTrackColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    // Tiempo
                    Text(
                        "${formatearTiempo(reproductor.currentPosition)} / ${formatearTiempo(duracion)}",
                        color = Color.White,
                        style = MaterialTheme.typography.labelSmall
                    )

                    // Botones centrales
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        IconButton(onClick = {
                            reproductor.seekTo(
                                (reproductor.currentPosition - 10_000).coerceAtLeast(0)
                            )
                        }) {
                            Icon(Icons.Default.Replay10, null,
                                tint = Color.White, modifier = Modifier.size(28.dp))
                        }

                        IconButton(
                            onClick  = {
                                if (reproductor.isPlaying) reproductor.pause()
                                else reproductor.play()
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.2f))
                        ) {
                            Icon(
                                if (reproduciendo) Icons.Default.Pause
                                else               Icons.Default.PlayArrow,
                                null,
                                tint     = Color.White,
                                modifier = Modifier.size(32.dp)
                            )
                        }

                        IconButton(onClick = {
                            reproductor.seekTo(
                                (reproductor.currentPosition + 10_000)
                                    .coerceAtMost(duracion)
                            )
                        }) {
                            Icon(Icons.Default.Forward10, null,
                                tint = Color.White, modifier = Modifier.size(28.dp))
                        }
                    }

                    // Silenciar
                    IconButton(onClick = {
                        reproductor.volume = if (reproductor.volume > 0f) 0f else 1f
                    }) {
                        Icon(
                            if (reproductor.volume > 0f) Icons.Default.VolumeUp
                            else Icons.Default.VolumeOff,
                            null, tint = Color.White
                        )
                    }
                }
            }
        }
    }
}

fun formatearTiempo(ms: Long): String {
    if (ms <= 0L) return "0:00"
    val seg  = (ms / 1000) % 60
    val min  = (ms / 1000) / 60
    val hora = min / 60
    return if (hora > 0) "%d:%02d:%02d".format(hora, min % 60, seg)
    else                 "%d:%02d".format(min, seg)
}