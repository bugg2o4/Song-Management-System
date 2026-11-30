package com.packtpub.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.packtpub.model.Song;

public interface SongRepository extends JpaRepository<Song, Integer> {

}
