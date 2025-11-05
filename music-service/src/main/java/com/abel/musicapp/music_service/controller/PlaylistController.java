package com.abel.musicapp.music_service.controller;

import com.abel.musicapp.music_service.entity.Playlist;
import com.abel.musicapp.music_service.entity.Song;
import com.abel.musicapp.music_service.service.PlaylistService;
import com.abel.musicapp.music_service.service.SongService;
import com.abel.musicapp.music_service.dto.PlaylistRequestDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/playlists")
public class PlaylistController {

    @Autowired
    private PlaylistService playlistService;

    @Autowired
    private SongService songService;

    @PostMapping
    public ResponseEntity<Playlist> createPlaylist(@RequestBody PlaylistRequestDTO dto) {
        Playlist playlist = new Playlist();
        playlist.setName(dto.getName());
        playlist.setDescription(dto.getDescription());

        if (dto.getSongIds() != null && !dto.getSongIds().isEmpty()) {
            List<Song> fullSongs = dto.getSongIds().stream()
                    .map(id -> songService.getSongById(id)
                            .orElseThrow(() -> new RuntimeException("Song not found: " + id)))
                    .toList();
            playlist.setSongs(fullSongs);
        }

        Playlist saved = playlistService.createPlaylist(playlist);
        return ResponseEntity.ok(saved);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Playlist> getPlaylistById(@PathVariable Long id) {
        return ResponseEntity.ok(playlistService.getPlaylistById(id));
    }

    @GetMapping
    public ResponseEntity<List<Playlist>> getAllPlaylists() {
        return ResponseEntity.ok(playlistService.getAllPlaylists());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Playlist> updatePlaylist(@PathVariable Long id, @RequestBody Playlist playlist) {
        if (playlist.getSongs() != null && !playlist.getSongs().isEmpty()) {
            List<Song> fullSongs = playlist.getSongs().stream()
                    .map(s -> songService.getSongById(s.getId())
                            .orElseThrow(() -> new RuntimeException("Song not found: " + s.getId())))
                    .toList();
            playlist.setSongs(fullSongs);
        }
        return ResponseEntity.ok(playlistService.updatePlaylist(id, playlist));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlaylist(@PathVariable Long id) {
        playlistService.deletePlaylist(id);
        return ResponseEntity.noContent().build();
    }
}
