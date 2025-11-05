package com.abel.musicapp.music_service.service.impl;

import com.abel.musicapp.music_service.entity.Album;
import com.abel.musicapp.music_service.entity.Song;
import com.abel.musicapp.music_service.repository.AlbumRepository;
import com.abel.musicapp.music_service.repository.SongRepository;
import com.abel.musicapp.music_service.service.SongService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SongServiceImpl implements SongService {

    @Autowired
    private SongRepository songRepository;

    @Autowired
    private AlbumRepository albumRepository;

    @Override
    public Song saveSong(Song song) {
        // 🎯 Attach the actual album entity from DB if album.id is provided
        if (song.getAlbum() != null && song.getAlbum().getId() != null) {
            Album album = albumRepository.findById(song.getAlbum().getId())
                    .orElseThrow(() -> new RuntimeException("Album not found with id " + song.getAlbum().getId()));
            song.setAlbum(album);
        }
        return songRepository.save(song);
    }

    @Override
    public List<Song> getAllSongs() {
        return songRepository.findAll();
    }

    @Override
    public Optional<Song> getSongById(Long id) {
        return songRepository.findById(id);
    }

    @Override
    public List<Song> getSongsByAlbum(Long albumId) {
        return songRepository.findByAlbum_Id(albumId);
    }

    @Override
    public List<Song> getSongsByGenre(String genre) {
        return songRepository.findByGenreIgnoreCase(genre);
    }

    @Override
    public void deleteSong(Long id) {
        songRepository.deleteById(id);
    }
}
