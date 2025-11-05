package com.abel.musicapp.music_service.service;

import com.abel.musicapp.music_service.entity.Artist;
import java.util.List;
import java.util.Optional;

public interface ArtistService {
    Artist saveArtist(Artist artist);
    List<Artist> getAllArtists();
    Optional<Artist> getArtistById(Long id);
    List<Artist> getArtistsByGenre(String genre);
    List<Artist> getArtistsWithAlbumsAfter(int year);
    void deleteArtist(Long id);
}
