
package com.packtpub.restapp;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.packtpub.model.Song;
import com.packtpub.service.SongService;

@RestController
@RequestMapping("/song")
public class SongController {

    private final SongService songService;

    public SongController(SongService songService) {
        this.songService = songService;
    }

    @GetMapping
    public Object getAllSongs() {
        return songService.getAllSongs();
    }

    @GetMapping("/{id}")
    public Song getSong(@PathVariable("id") Integer id) {
        return songService.getSong(id);
    }

    @PostMapping
    public Map<String, Object> createSong(
            @RequestParam("songId") Integer songId,
            @RequestParam("title") String title,
            @RequestParam("artist") String artist,
            @RequestParam("releaseyear") Integer releaseyear) {

        songService.createSong(songId, title, artist, releaseyear);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("result", "added");
        return result;
    }

    @PutMapping
    public Map<String, Object> updateSong(
            @RequestParam("songId") Integer songId,
            @RequestParam("title") String title,
            @RequestParam("artist") String artist,
            @RequestParam("releaseyear") Integer releaseyear) {

        songService.updateSong(songId, title, artist, releaseyear);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("result", "updated");
        return result;
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> deleteSong(
            @PathVariable("id") Integer id) {

        songService.deleteSong(id);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("result", "deleted");
        return result;
    }
}
