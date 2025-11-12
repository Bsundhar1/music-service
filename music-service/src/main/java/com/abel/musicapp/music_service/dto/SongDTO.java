package com.abel.musicapp.music_service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SongDTO {

    @NotBlank(message = "Song title cannot be blank")
    @Size(min = 2, max = 100)
    private String title;

    @Min(value = 1, message = "Duration must be positive")
    private int duration;

    @NotBlank(message = "Genre cannot be blank")
    private String genre;

    private Long albumId; // Link to album

    private String filePath;

}
