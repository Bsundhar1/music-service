package com.abel.musicapp.music_service.entity;

import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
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
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Album {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @NotBlank(message = "Album title cannot be blank")
    @Size(min = 2, max = 100, message = "Album title must be between 2 and 100 characters")
    private String title;

    private int releaseYear;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artist_id")
    @JsonIgnoreProperties({"albums", "songs"}) // only ignore the recursive lists
    private Artist artist;



    @OneToMany(mappedBy = "album", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference // forward side for Song
    private List<Song> songs;

    public int getTotalDuration() {
        if (songs == null) return 0;
        return songs.stream().mapToInt(Song::getDuration).sum();
    }
}
