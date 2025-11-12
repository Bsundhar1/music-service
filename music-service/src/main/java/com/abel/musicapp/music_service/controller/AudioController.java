package com.abel.musicapp.music_service.controller;

import com.abel.musicapp.music_service.entity.Song;
import com.abel.musicapp.music_service.repository.SongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/audio")
@CrossOrigin(origins = "*")
public class AudioController {

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Autowired
    private SongRepository songRepository;

    // ✅ Upload audio and optionally link to a Song entity
    @PostMapping("/upload")
    public ResponseEntity<String> uploadAudio(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "songId", required = false) Long songId) {
        try {
            Path copyLocation = Paths.get(uploadDir, file.getOriginalFilename());
            Files.createDirectories(copyLocation.getParent());
            Files.copy(file.getInputStream(), copyLocation, StandardCopyOption.REPLACE_EXISTING);

            if (songId != null) {
                Optional<Song> songOpt = songRepository.findById(songId);
                if (songOpt.isPresent()) {
                    Song song = songOpt.get();
                    song.setFilePath(file.getOriginalFilename());
                    songRepository.save(song);
                    return ResponseEntity.ok("✅ Uploaded and linked to song ID: " + songId);
                } else {
                    return ResponseEntity.status(404)
                            .body("⚠️ Song with ID " + songId + " not found — file uploaded but not linked.");
                }
            }

            return ResponseEntity.ok("✅ Uploaded successfully: " + file.getOriginalFilename());
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("❌ Upload failed");
        }
    }

    // ✅ Stream audio for playback (supports .mp3, .wav, .flac, .ogg, .m4a)
    @GetMapping("/stream/{filename:.+}")
    public ResponseEntity<InputStreamResource> streamAudio(
            @PathVariable String filename,
            @RequestHeader(value = "Range", required = false) String rangeHeader) {

        try {
            File file = Paths.get(uploadDir).resolve(filename).normalize().toFile();
            if (!file.exists()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(null);
            }

            long fileLength = file.length();
            long rangeStart = 0;
            long rangeEnd = fileLength - 1;

            if (rangeHeader != null && rangeHeader.startsWith("bytes=")) {
                String[] ranges = rangeHeader.substring(6).split("-");
                try {
                    rangeStart = Long.parseLong(ranges[0]);
                    if (ranges.length > 1 && !ranges[1].isEmpty()) {
                        rangeEnd = Long.parseLong(ranges[1]);
                    }
                } catch (NumberFormatException ignored) {}
            }

            if (rangeEnd >= fileLength) rangeEnd = fileLength - 1;
            long contentLength = rangeEnd - rangeStart + 1;

            FileInputStream inputStream = new FileInputStream(file);
            inputStream.skip(rangeStart);
            InputStreamResource resource = new InputStreamResource(inputStream);

            // ✅ Correct MIME type detection for all formats
            String mimeType = getContentType(filename);

            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_TYPE, mimeType);
            headers.add(HttpHeaders.ACCEPT_RANGES, "bytes");
            headers.add(HttpHeaders.CONTENT_LENGTH, String.valueOf(contentLength));
            headers.add(HttpHeaders.CONTENT_RANGE, "bytes " + rangeStart + "-" + rangeEnd + "/" + fileLength);
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filename + "\"");

            HttpStatus status = (rangeHeader != null) ? HttpStatus.PARTIAL_CONTENT : HttpStatus.OK;

            return ResponseEntity.status(status)
                    .headers(headers)
                    .body(resource);

        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).build();
        }
    }

    // ✅ Helper method for correct MIME type detection
    private String getContentType(String filename) {
        String lower = filename.toLowerCase();
        if (lower.endsWith(".mp3")) return "audio/mpeg";
        if (lower.endsWith(".wav")) return "audio/wav";
        if (lower.endsWith(".flac")) return "audio/x-flac";
        if (lower.endsWith(".ogg")) return "audio/ogg";
        if (lower.endsWith(".m4a")) return "audio/mp4";
        return "application/octet-stream"; // fallback
    }
}
