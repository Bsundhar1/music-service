package com.abel.musicapp.music_service.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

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
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Playlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @NotBlank(message = "Playlist name cannot be blank")
    @Size(min = 2, max = 100, message = "Playlist name must be between 2 and 100 characters")
    private String name;

    private String description;

    @ManyToMany
    @JoinTable(
            name = "playlist_songs",
            joinColumns = @JoinColumn(name = "playlist_id"),
            inverseJoinColumns = @JoinColumn(name = "song_id")
    )
    @JsonIgnoreProperties({"album", "artists", "hibernateLazyInitializer", "handler"})
    private List<Song> songs;

    public int getTotalDuration() {
        if (songs == null || songs.isEmpty()) return 0;
        return songs.stream().mapToInt(Song::getDuration).sum();
    }
}

