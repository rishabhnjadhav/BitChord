package com.music.bitchord

import com.music.bitchord.data.discord.DiscordRPC
import com.music.bitchord.data.model.Song
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** The artwork hover tooltip names the track when audio quality is enabled. */
class DiscordArtworkTooltipTest {

    private val song = Song(
        videoId = "abcdefghijk",
        title = "Current Song",
        artist = "Artist",
        thumbnailUrl = "https://example.com/art.jpg",
    )

    @Test
    fun `artwork tooltip is the current song title when quality is enabled`() {
        assertEquals(
            "Current Song",
            DiscordRPC.artworkTooltip(song, "Hi-Res Lossless · FLAC · 4608 kbps"),
        )
    }

    @Test
    fun `artwork tooltip is absent when quality is disabled`() {
        assertNull(DiscordRPC.artworkTooltip(song, null))
    }
}
