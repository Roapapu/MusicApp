package com.diegoroa.musicapp

import com.diegoroa.musicapp.data.network.NetworkModule
import kotlinx.coroutines.runBlocking
import org.junit.Test
import org.junit.Assert.*

class ApiTest {
    @Test
    fun testGetAlbums() = runBlocking {
        try {
            val albums = NetworkModule.musicApiService.getAlbums()
            assertTrue(albums.isNotEmpty())
            println("ALBUMS FETCHED: ${albums.size}")
            println("FIRST ALBUM: ${albums[0]}")
        } catch (e: Exception) {
            e.printStackTrace()
            fail("Exception thrown: ${e.message}")
        }
    }

    @Test
    fun testGetAlbumById() = runBlocking {
        try {
            val album = NetworkModule.musicApiService.getAlbumById("69f90c5e2fa93270c1903690")
            assertNotNull(album)
            assertEquals("The Dark Side of the Moon", album.title)
        } catch (e: Exception) {
            e.printStackTrace()
            fail("Exception thrown: ${e.message}")
        }
    }
}
