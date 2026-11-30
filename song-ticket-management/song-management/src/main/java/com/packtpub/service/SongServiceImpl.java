
package com.packtpub.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.packtpub.model.Song;
import com.packtpub.model.repository.SongRepository;

@Service
public class SongServiceImpl implements SongService {

    private final SongRepository songRepository;

    public SongServiceImpl(SongRepository songRepository) {
        this.songRepository = songRepository;
    }

    @Override
    public List<Song> getAllSongs() {
        return songRepository.findAll();
    }

    @Override
    public Song getSong(Integer songId) {
        return songRepository.findById(songId)
                .orElseThrow(() ->
                    new RuntimeException("Song not found: " + songId));
    }

    @Override
    public void createSong(Integer songId, String title, String artist, Integer releaseyear) {

        Song song = new Song(songId, title, artist, releaseyear);

        songRepository.save(song);
    }

    @Override
    public void updateSong(Integer songId, String title, String artist, Integer releaseyear) {

        Song song = getSong(songId);

        song.setTitle(title);
        song.setArtist(artist);
        song.setReleaseyear(releaseyear);

        songRepository.save(song);
    }

    @Override
    public void deleteSong(Integer songId) {
        songRepository.deleteById(songId);
    }
}
