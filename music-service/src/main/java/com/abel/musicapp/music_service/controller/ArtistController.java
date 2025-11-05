package com.abel.musicapp.music_service.controller;

import com.abel.musicapp.music_service.entity.Artist;
import com.abel.musicapp.music_service.service.ArtistService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/artists")
public class ArtistController {

    @Autowired
    private ArtistService artistService;

    @PostMapping(consumes = "application/json", produces = "application/json")
    public ResponseEntity<Artist> createArtist(@Valid @RequestBody Artist artist) {
        Artist savedArtist = artistService.saveArtist(artist);
        return ResponseEntity.ok(savedArtist);
    }


    @GetMapping
    public ResponseEntity<List<Artist>> getAllArtists() {
        return ResponseEntity.ok(artistService.getAllArtists());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Artist> getArtistById(@PathVariable Long id) {
        return artistService.getArtistById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<Artist>> getArtistsByGenre(@PathVariable String genre) {
        return ResponseEntity.ok(artistService.getArtistsByGenre(genre));
    }

    @GetMapping("/after/{year}")
    public ResponseEntity<List<Artist>> getArtistsWithAlbumsAfter(@PathVariable int year) {
        return ResponseEntity.ok(artistService.getArtistsWithAlbumsAfter(year));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArtist(@PathVariable Long id) {
        artistService.deleteArtist(id);
        return ResponseEntity.noContent().build();
    }
}
