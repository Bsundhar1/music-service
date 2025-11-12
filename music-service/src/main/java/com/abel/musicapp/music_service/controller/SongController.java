package com.abel.musicapp.music_service.controller;

import com.abel.musicapp.music_service.dto.SongDTO;
import com.abel.musicapp.music_service.entity.Album;
import com.abel.musicapp.music_service.entity.Song;
import com.abel.musicapp.music_service.service.SongService;
import com.abel.musicapp.music_service.service.AlbumService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/songs")
public class SongController {

    @Autowired
    private SongService songService;

    @Autowired
    private AlbumService albumService; // ✅ Add this

    @PostMapping
    public ResponseEntity<Song> createSong(@Valid @RequestBody SongDTO songDTO) {
        Album album = albumService.getAlbumById(songDTO.getAlbumId())
                .orElseThrow(() -> new RuntimeException("Album not found with id " + songDTO.getAlbumId()));

        Song song = Song.builder()
                .title(songDTO.getTitle())
                .duration(songDTO.getDuration())
                .genre(songDTO.getGenre())
                .album(album)
                .filePath(songDTO.getFilePath()) // 👈 Added
                .build();

        Song savedSong = songService.saveSong(song);
        return ResponseEntity.ok(savedSong);
    }



    @GetMapping
    public ResponseEntity<List<Song>> getAllSongs() {
        return ResponseEntity.ok(songService.getAllSongs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Song> getSongById(@PathVariable Long id) {
        return songService.getSongById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/album/{albumId}")
    public ResponseEntity<List<Song>> getSongsByAlbum(@PathVariable Long albumId) {
        return ResponseEntity.ok(songService.getSongsByAlbum(albumId));
    }

    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<Song>> getSongsByGenre(@PathVariable String genre) {
        return ResponseEntity.ok(songService.getSongsByGenre(genre));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSong(@PathVariable Long id) {
        songService.deleteSong(id);
        return ResponseEntity.noContent().build();
    }
}
