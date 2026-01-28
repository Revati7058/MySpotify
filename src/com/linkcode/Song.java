package com.linkcode;


class Song {
    String title, artist, album, genre;
    int duration; // seconds

    public Song(String t, String ar, String al, String g, int d) {
        title = t;
        artist = ar;
        album = al;
        genre = g;
        duration = d;
    }

    public String durationMMSS() {
        return String.format("%02d:%02d", duration / 60, duration % 60);
    }

    public String toString() {
        return title + " | " + artist + " | " + genre + " | " + durationMMSS();
    }
}
