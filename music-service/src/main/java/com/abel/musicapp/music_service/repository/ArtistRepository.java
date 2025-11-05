package com.abel.musicapp.music_service.repository;
import com.abel.musicapp.music_service.entity.Artist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface ArtistRepository extends JpaRepository<Artist, Long>{
    // Derived query: find artists by genre
    List<Artist> findByGenre(String genre);

    // Custom JPQL query example: find artists who have released albums after a given year
    @Query("SELECT DISTINCT a FROM Artist a JOIN a.albums al WHERE al.releaseYear > :year")
    List<Artist> findArtistsWithAlbumsAfter(int year);
}
