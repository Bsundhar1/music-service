package com.abel.musicapp.music_service.repository;

import com.abel.musicapp.music_service.entity.Album;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlbumRepository extends JpaRepository<Album, Long> {

    // Derived query: find albums by release year
    List<Album> findByReleaseYear(int year);

    // Derived query: find albums by artist ID
    List<Album> findByArtist_Id(Long artistId);

    List<Album> findByReleaseYearGreaterThan(int year);


    // Custom query: find albums containing a song title (case insensitive)
    @Query("SELECT al FROM Album al JOIN al.songs s WHERE LOWER(s.title) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Album> findAlbumsBySongTitleKeyword(String keyword);
}
