package com.abel.musicapp.music_service.service;

import com.abel.musicapp.music_service.entity.Album;
import java.util.List;
import java.util.Optional;

public interface AlbumService {
    Album saveAlbum(Album album);
    List<Album> getAllAlbums();
    Optional<Album> getAlbumById(Long id);
    List<Album> getAlbumsByArtist(Long artistId);
    List<Album> getAlbumsReleasedAfter(int year);
    void deleteAlbum(Long id);
}
