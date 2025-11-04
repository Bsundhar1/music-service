package com.abel.musicapp.music_service.repository;

import com.abel.musicapp.music_service.entity.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SongRepository extends JpaRepository<Song, Long> {

    // Derived query: find songs by title containing a keyword (case-insensitive)
    List<Song> findByTitleContainingIgnoreCase(String keyword);

    // Derived query: find songs by album
    List<Song> findByAlbumId(Long albumId);

    // Custom query: find songs by artist name
    @Query("SELECT s FROM Song s JOIN s.artists a WHERE LOWER(a.name) = LOWER(:artistName)")
    List<Song> findSongsByArtistName(String artistName);
}
