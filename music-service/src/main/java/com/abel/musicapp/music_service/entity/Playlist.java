package com.abel.musicapp.music_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "playlists")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"songs"})
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Playlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    // A playlist can have multiple songs, and a song can be in multiple playlists
    @ManyToMany
    @JoinTable(
            name = "playlist_songs", // join table name
            joinColumns = @JoinColumn(name = "playlist_id"), // foreign key in join table for playlist
            inverseJoinColumns = @JoinColumn(name = "song_id") // foreign key in join table for song
    )
    private List<Song> songs;

    // Helper method to calculate total duration of playlist
    public int getTotalDuration() {
        if (songs == null || songs.isEmpty()) return 0;
        return songs.stream().mapToInt(Song::getDuration).sum();
    }
}
