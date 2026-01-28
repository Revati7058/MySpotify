package com.linkcode;

import java.util.*;

class User {
    String username, password;

    HashMap<String, ArrayList<Song>> playlists = new HashMap<>();
    ArrayList<Song> recentlyPlayed = new ArrayList<>();
    HashSet<Song> favorites = new HashSet<>();

    public User(String u, String p) {
        username = u;
        password = p;
    }

    void createPlaylist(String name) {
        playlists.put(name, new ArrayList<>());
        System.out.println("Playlist created");
    }

    void addSong(String pl, Song s) throws Exception {
        ArrayList<Song> list = playlists.get(pl);
        if (list == null) throw new PlaylistNotFoundException("Playlist not found");
        list.add(s);
        System.out.println("Song added");
    }

    void removeSong(String pl, int index) throws Exception {
        ArrayList<Song> list = playlists.get(pl);
        if (list == null) throw new PlaylistNotFoundException("Playlist not found");
        if (list.isEmpty()) throw new EmptyPlaylistException("Playlist empty");
        if (index < 0 || index >= list.size()) throw new SongNotFoundException("Invalid song index");
        list.remove(index);
        System.out.println("Song removed");
    }

    void playSong(Song s) throws InterruptedException {
        System.out.println("Now Playing: " + s);
        recentlyPlayed.add(0, s);
        if (recentlyPlayed.size() > 5) recentlyPlayed.remove(5);
        Thread.sleep(1500);
    }

//    void shufflePlay(String pl) throws Exception {
//        ArrayList<Song> list = playlists.get(pl);
//        if (list == null || list.isEmpty())
//            throw new EmptyPlaylistException("Playlist empty");
//        Song s = list.get(new Random().nextInt(list.size()));
//        playSong(s);
//    }

    void addFavorite(Song s) {
        favorites.add(s);
        System.out.println("Added to Favorites ");
    }

    int totalDuration(String pl) throws Exception {
        ArrayList<Song> list = playlists.get(pl);
        if (list == null || list.isEmpty())
            throw new EmptyPlaylistException("Playlist empty");
        int sum = 0;
        for (Song s : list) sum += s.duration;
        return sum;
    }
 // Rename Playlist
    void renamePlaylist(String oldName, String newName) throws Exception {
        if (!playlists.containsKey(oldName))
            throw new PlaylistNotFoundException("Playlist not found");

        if (playlists.containsKey(newName))
            throw new Exception("Playlist name already exists");

        playlists.put(newName, playlists.remove(oldName));
        System.out.println("Playlist renamed successfully");
    }

    // Delete Playlist
    void deletePlaylist(String name) throws Exception {
        if (!playlists.containsKey(name))
            throw new PlaylistNotFoundException("Playlist not found");

        playlists.remove(name);
        System.out.println("Playlist deleted successfully");
    }
    
 // Export playlist to text format
    void exportPlaylist(String pl) throws Exception {

        ArrayList<Song> list = playlists.get(pl);
        if (list == null || list.isEmpty())
            throw new EmptyPlaylistException("Playlist empty");

        System.out.println("\n--- Playlist Export : " + pl + " ---");

        int i = 1;
        for (Song s : list) {
            String line = String.format(
                "%d. %-20s | %-15s | %-10s | %d sec",
                i++, s.title, s.artist, s.genre, s.duration
            );
            System.out.println(line);
        }
    }

    // Sort playlist alphabetically
    void sortPlaylistByTitle(String pl) throws Exception {

        ArrayList<Song> list = playlists.get(pl);
        if (list == null || list.isEmpty())
            throw new EmptyPlaylistException("Playlist empty");

        Collections.sort(list,
            (a, b) -> a.title.compareToIgnoreCase(b.title));

        System.out.println("Playlist sorted alphabetically");
    }

    // Sort playlist by duration
    void sortPlaylistByDuration(String pl) throws Exception {

        ArrayList<Song> list = playlists.get(pl);
        if (list == null || list.isEmpty())
            throw new EmptyPlaylistException("Playlist empty");

        Collections.sort(list,
            (a, b) -> a.duration - b.duration);

        System.out.println("Playlist sorted by duration");
    }
    
    void showPlaylistsWithSongs() {

        if (playlists.isEmpty()) {
            System.out.println("No playlists created yet.");
            return;
        }

        for (String playlistName : playlists.keySet()) {

            System.out.println("\nPlaylist: " + playlistName);
            ArrayList<Song> list = playlists.get(playlistName);

            if (list.isEmpty()) {
                System.out.println("  No songs added");
            } else {
                for (int i = 0; i < list.size(); i++) {
                    System.out.println("  " + i + ". " + list.get(i));
                }
            }
        }
    }



}
