package com.abel.musicapp.music_service.repository;

import com.abel.musicapp.music_service.entity.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SongRepository extends JpaRepository<Song, Long> {

    // Find songs by title (case-insensitive)
    List<Song> findByTitleContainingIgnoreCase(String keyword);

    // Find songs by album ID
    List<Song> findByAlbum_Id(Long albumId);

    // ✅ Find songs by genre (case-insensitive)
    List<Song> findByGenreIgnoreCase(String genre);

    // Find songs by artist name
    @Query("SELECT s FROM Song s JOIN s.artists a WHERE LOWER(a.name) = LOWER(:artistName)")
    List<Song> findSongsByArtistName(String artistName);
}
