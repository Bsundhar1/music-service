package com.abel.musicapp.music_service.service.impl;

import com.abel.musicapp.music_service.entity.Artist;
import com.abel.musicapp.music_service.repository.ArtistRepository;
import com.abel.musicapp.music_service.service.ArtistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArtistServiceImpl implements ArtistService {

    @Autowired
    private ArtistRepository artistRepository;

    @Override
    public Artist saveArtist(Artist artist) {
        return artistRepository.save(artist);
    }

    @Override
    public List<Artist> getAllArtists() {
        return artistRepository.findAll();
    }

    @Override
    public Optional<Artist> getArtistById(Long id) {
        return artistRepository.findById(id);
    }

    @Override
    public List<Artist> getArtistsByGenre(String genre) {
        return artistRepository.findByGenre(genre);
    }

    @Override
    public List<Artist> getArtistsWithAlbumsAfter(int year) {
        return artistRepository.findArtistsWithAlbumsAfter(year);
    }

    @Override
    public void deleteArtist(Long id) {
        artistRepository.deleteById(id);
    }
}
