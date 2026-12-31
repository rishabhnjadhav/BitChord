package com.music.bitchord

import com.music.bitchord.data.discord.DiscordRPC
import com.music.bitchord.data.model.Song
import org.junit.Assert.assertEquals
import org.junit.Test

/** The artwork hover tooltip always names the track, independent of audio quality. */
class DiscordArtworkTooltipTest {

    @Test
    fun `artwork tooltip is the current song title`() {
        val song = Song(
            videoId = "abcdefghijk",
            title = "Current Song",
            artist = "Artist",
            thumbnailUrl = "https://example.com/art.jpg",
        )

        assertEquals("Current Song", DiscordRPC.artworkTooltip(song))
    }
}
