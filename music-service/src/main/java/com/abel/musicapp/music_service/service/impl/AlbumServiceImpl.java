package com.abel.musicapp.music_service.service.impl;

import com.abel.musicapp.music_service.entity.Album;
import com.abel.musicapp.music_service.entity.Artist;
import com.abel.musicapp.music_service.repository.AlbumRepository;
import com.abel.musicapp.music_service.repository.ArtistRepository;
import com.abel.musicapp.music_service.service.AlbumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlbumServiceImpl implements AlbumService {

    @Autowired
    private AlbumRepository albumRepository;

    @Autowired
    private ArtistRepository artistRepository;

    @Override
    public Album saveAlbum(Album album) {
        // 🎯 Attach the actual artist entity from DB if artist.id is provided
        if (album.getArtist() != null && album.getArtist().getId() != null) {
            Artist artist = artistRepository.findById(album.getArtist().getId())
                    .orElseThrow(() -> new RuntimeException("Artist not found with id " + album.getArtist().getId()));
            album.setArtist(artist);
        }
        return albumRepository.save(album);
    }

    @Override
    public List<Album> getAllAlbums() {
        return albumRepository.findAll();
    }

    @Override
    public Optional<Album> getAlbumById(Long id) {
        return albumRepository.findById(id);
    }

    @Override
    public List<Album> getAlbumsByArtist(Long artistId) {
        return albumRepository.findByArtist_Id(artistId);
    }

    @Override
    public List<Album> getAlbumsReleasedAfter(int year) {
        return albumRepository.findByReleaseYearGreaterThan(year);
    }

    @Override
    public void deleteAlbum(Long id) {
        albumRepository.deleteById(id);
    }
}
