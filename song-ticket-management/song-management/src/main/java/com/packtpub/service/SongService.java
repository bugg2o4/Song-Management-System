
package com.packtpub.service;

import java.util.List;
import com.packtpub.model.Song;

public interface SongService {

    List<Song> getAllSongs();

    Song getSong(Integer songId);

    void createSong(Integer songId, String title, String artist, Integer releaseyear);

    void updateSong(Integer songId, String title, String artist, Integer releaseyear);

    void deleteSong(Integer songId);
}
