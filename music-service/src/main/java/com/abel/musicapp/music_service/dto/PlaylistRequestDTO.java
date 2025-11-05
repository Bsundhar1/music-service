package com.abel.musicapp.music_service.dto;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlaylistRequestDTO {
    private String name;
    private String description;
    private List<Long> songIds; // only IDs from frontend
}
