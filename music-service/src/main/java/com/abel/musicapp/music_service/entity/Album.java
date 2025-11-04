package com.abel.musicapp.music_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
@Entity
@Table(name = "albums")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"artist", "songs"})
@EqualsAndHashCode(onlyExplicitlyIncluded = true)

public class Album {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include

    private Long id;

    @Column(nullable = false)
    private String title;

    private int releaseYear;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artist_id", nullable = false)
    private Artist artist;

    @OneToMany(mappedBy = "album", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Song> songs;

    public int getTotalDuration() {
        if (songs == null) return 0;
        return songs.stream().mapToInt(Song::getDuration).sum();
    }
}
