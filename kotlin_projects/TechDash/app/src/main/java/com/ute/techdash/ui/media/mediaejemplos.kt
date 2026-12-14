package com.ute.techdash.ui.media

// 📁 URLs de ejemplo para pruebas (fuentes públicas, gratuitas y verificadas con HTTP 200/206)
object MediaEjemplos {
    // Video MP4 directo (Big Buck Bunny 720p)
    // ⚠ Verificado: la URL anterior de commondatastorage.googleapis.com devuelve 403 AccessDenied
    const val VIDEO_MP4   =
        "https://test-videos.co.uk/vids/bigbuckbunny/mp4/h264/720/Big_Buck_Bunny_720_10s_5MB.mp4"

    // Video HLS (streaming adaptativo)
    // ⚠ Verificado: la URL anterior de demo.unified-streaming.com devuelve 404
    const val VIDEO_HLS   =
        "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8"

    // Audio MP3 directo
    const val AUDIO_MP3   =
        "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3"

    // Radio online (stream continuo)
    const val RADIO_STREAM =
        "https://stream.live.vc.bbcmedia.co.uk/bbc_world_service"
}