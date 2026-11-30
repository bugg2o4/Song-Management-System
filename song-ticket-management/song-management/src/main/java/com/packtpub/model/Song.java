
package com.packtpub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "song")
public class Song {

    @Id
    private Integer id;

    private String title;

    private String artist;

    private Integer releaseyear;

    public Song() {
    }

    public Song(Integer id, String title, String artist, Integer releaseyear) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.releaseyear = releaseyear;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public Integer getReleaseyear() {
        return releaseyear;
    }

    public void setReleaseyear(Integer releaseyear) {
        this.releaseyear = releaseyear;
    }
}
