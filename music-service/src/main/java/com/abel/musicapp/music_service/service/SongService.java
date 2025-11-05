package com.abel.musicapp.music_service.service;

import com.abel.musicapp.music_service.entity.Song;
import java.util.List;
import java.util.Optional;

public interface SongService {
    Song saveSong(Song song);
    List<Song> getAllSongs();
    Optional<Song> getSongById(Long id);
    List<Song> getSongsByAlbum(Long albumId);
    List<Song> getSongsByGenre(String genre);
    void deleteSong(Long id);
}
