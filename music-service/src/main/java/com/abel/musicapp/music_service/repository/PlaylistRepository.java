package com.abel.musicapp.music_service.repository;

import com.abel.musicapp.music_service.entity.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlaylistRepository extends JpaRepository<Playlist, Long> {

    // Derived query: find playlists by name (case-insensitive)
    List<Playlist> findByNameContainingIgnoreCase(String name);

    // Custom query: find playlists containing a specific song
    @Query("SELECT DISTINCT p FROM Playlist p JOIN p.songs s WHERE s.id = :songId")
    List<Playlist> findPlaylistsBySongId(Long songId);
}
