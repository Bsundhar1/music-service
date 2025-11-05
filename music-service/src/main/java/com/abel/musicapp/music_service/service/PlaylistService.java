package com.abel.musicapp.music_service.service;

import com.abel.musicapp.music_service.entity.Playlist;
import java.util.List;

public interface PlaylistService {
    Playlist createPlaylist(Playlist playlist);
    Playlist getPlaylistById(Long id);
    List<Playlist> getAllPlaylists();
    Playlist updatePlaylist(Long id, Playlist playlist);
    void deletePlaylist(Long id);
}
