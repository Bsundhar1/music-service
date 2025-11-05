package com.abel.musicapp.music_service.controller;

import com.abel.musicapp.music_service.entity.Album;
import com.abel.musicapp.music_service.service.AlbumService;
import com.abel.musicapp.music_service.service.ArtistService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/albums")
public class AlbumController {

    @Autowired
    private AlbumService albumService;

    @Autowired
    private ArtistService artistService; // ✅ Add this

    @PostMapping
    public ResponseEntity<Album> createAlbum(@RequestBody Map<String, Object> payload) {
        try {
            String title = (String) payload.get("title");
            Integer releaseYear = (Integer) payload.get("releaseYear");
            Long artistId = Long.valueOf(payload.get("artistId").toString());

            Album album = new Album();
            album.setTitle(title);
            album.setReleaseYear(releaseYear);

            // ✅ Link artist entity
            artistService.getArtistById(artistId).ifPresent(album::setArtist);

            Album savedAlbum = albumService.saveAlbum(album);
            return ResponseEntity.ok(savedAlbum);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Album>> getAllAlbums() {
        return ResponseEntity.ok(albumService.getAllAlbums());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Album> getAlbumById(@PathVariable Long id) {
        return albumService.getAlbumById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/artist/{artistId}")
    public ResponseEntity<List<Album>> getAlbumsByArtist(@PathVariable Long artistId) {
        return ResponseEntity.ok(albumService.getAlbumsByArtist(artistId));
    }

    @GetMapping("/after/{year}")
    public ResponseEntity<List<Album>> getAlbumsReleasedAfter(@PathVariable int year) {
        return ResponseEntity.ok(albumService.getAlbumsReleasedAfter(year));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAlbum(@PathVariable Long id) {
        albumService.deleteAlbum(id);
        return ResponseEntity.noContent().build();
    }
}

