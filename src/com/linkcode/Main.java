package com.linkcode;
import java.util.*;

public class Main {
	
    static Scanner sc = new Scanner(System.in);
    static HashMap<String, User> users = new HashMap<>();
    static ArrayList<Song> library = new ArrayList<>();
    static User currentUser;

    public static void main(String[] args) {
    	
        loadSongs();

        while (true) {
        	
        	
        	System.out.println("\n--------My Spotify-------");
            System.out.println("\n1.Signup");
            System.out.println("2.Login");
            System.out.println("3.Exit");
            System.out.println("\nEnter your choice:");
            int ch = sc.nextInt();

            try {
                if (ch == 1) signup();
                else if (ch == 2) { login(); userMenu(); }
                else break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static void signup() {
        System.out.print("Username: ");
        String u = sc.next();
        System.out.print("Password: ");
        String p = sc.next();
        users.put(u, new User(u, p));
        System.out.println("Signup successful");
    }

    static void login() throws InvalidLoginException {
        System.out.print("Username: ");
        String u = sc.next();
        System.out.print("Password: ");
        String p = sc.next();

        User user = users.get(u);
        if (user == null || !user.password.equals(p))
            throw new InvalidLoginException("Invalid login");

        currentUser = user;
        System.out.println("Login successful");
    }

    static void userMenu() throws Exception {
        while (true) {
        	System.out.println("\n......User Dashboard.....");
            System.out.println("\n1.Create Playlist");
            System.out.println("2.Add Song");
            System.out.println("3.Show Playlists & Songs");
            System.out.println("4.Remove Song");
            System.out.println("5.Play Song");
            System.out.println("6.Favorite");
            System.out.println("7.Total Time");
            System.out.println("8.Rename Playlist");
            System.out.println("9.Delete Playlist");
            System.out.println("10.Search Songs");
            System.out.println("11.Filter Songs (Under 3 min)");
            System.out.println("12.Export Playlist");
            System.out.println("13.Sort Playlist by Title");
            System.out.println("14.Sort Playlist by Duration");
            System.out.println("15.Logout");
            
            System.out.println("\nEnter your choice:");
            
            
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Playlist name: ");
                currentUser.createPlaylist(sc.next());
            }
            else if (ch == 2) {
                showLibrary();
                System.out.print("Playlist Name: ");
                String pl = sc.next();
                System.out.print("Song index: ");
                currentUser.addSong(pl, library.get(sc.nextInt()));
            }
            else if (ch == 3) {
                currentUser.showPlaylistsWithSongs();
            }
            else if (ch == 4) {
                System.out.print("Playlist Name: ");
                String pl = sc.next();
                ArrayList<Song> list = currentUser.playlists.get(pl);
                for (int i = 0; i < list.size(); i++)
                    System.out.println(i + " " + list.get(i));
                System.out.print("Index: ");
                currentUser.removeSong(pl, sc.nextInt());
            }
            else if (ch == 5) {
                showLibrary();
                currentUser.playSong(library.get(sc.nextInt()));
            }
//            else if (ch == 5) {
//                System.out.print("Playlist Name: ");
//                currentUser.shufflePlay(sc.next());
//            }
            else if (ch == 6) {
                showLibrary();
                currentUser.addFavorite(library.get(sc.nextInt()));
            }
            else if (ch == 7) {
                System.out.print("Playlist Name: ");
                int t = currentUser.totalDuration(sc.next());
                System.out.println("Total Time: " + (t/60) + " min");
            }
            else if (ch == 8) {
                System.out.print("Old Playlist Name: ");
                String oldName = sc.next();
                System.out.print("New Playlist Name: ");
                String newName = sc.next();
                currentUser.renamePlaylist(oldName, newName);
            }

            else if (ch == 9) {
                System.out.print("Playlist Name: ");
                currentUser.deletePlaylist(sc.next());
            }

            else if (ch == 10) { 
            	searchSongs();
            }        
            else if (ch == 11) { 
            	filterByDuration();
            }   
            else if (ch == 12) {
                System.out.print("Playlist Name: ");
                currentUser.exportPlaylist(sc.next());
            }
            else if (ch == 13) {
                System.out.print("Playlist Name: ");
                currentUser.sortPlaylistByTitle(sc.next());
            }
            else if (ch == 14) {
                System.out.print("Playlist Name: ");
                currentUser.sortPlaylistByDuration(sc.next());
            }
            else if (ch == 15) {
            	System.out.println(" Logged out successfully");
               
                break; 
            }

           
        }
    }
    
  
    static void showLibrary() {
        for (int i = 0; i < library.size(); i++)
            System.out.println(i + " " + library.get(i));
    }
    static void loadSongs() {

        // 1. Arijit Singh (5 songs)
        library.add(new Song("Tum Hi Ho", "Arijit Singh", "Aashiqui 2", "Romantic", 280));
        library.add(new Song("Kesariya", "Arijit Singh", "Brahmastra", "Love", 270));
        library.add(new Song("Channa Mereya", "Arijit Singh", "Ae Dil Hai Mushkil", "Sad", 300));
        library.add(new Song("Raabta", "Arijit Singh", "Agent Vinod", "Romantic", 260));
        library.add(new Song("Phir Le Aaya Dil", "Arijit Singh", "Barfi", "Melody", 290));

        // 2. Atif Aslam (5 songs)
        library.add(new Song("Tera Hone Laga Hoon", "Atif Aslam", "Ajab Prem Ki Ghazab Kahani", "Romantic", 275));
        library.add(new Song("Jeene Laga Hoon", "Atif Aslam", "Ramaiya Vastavaiya", "Love", 260));
        library.add(new Song("Pehli Nazar Mein", "Atif Aslam", "Race", "Romantic", 265));
        library.add(new Song("Dil Diyan Gallan", "Atif Aslam", "Tiger Zinda Hai", "Love", 280));
        library.add(new Song("Tu Jaane Na", "Atif Aslam", "Ajab Prem Ki Ghazab Kahani", "Sad", 290));

        // 3. Ed Sheeran (5 songs)
        library.add(new Song("Perfect", "Ed Sheeran", "Divide", "Love", 260));
        library.add(new Song("Shape of You", "Ed Sheeran", "Divide", "Dance", 240));
        library.add(new Song("Photograph", "Ed Sheeran", "Multiply", "Emotional", 258));
        library.add(new Song("Thinking Out Loud", "Ed Sheeran", "X", "Romantic", 150));
        library.add(new Song("Bad Habits", "Ed Sheeran", "Equals", "Pop", 231));

        // 4. A.R. Rahman (5 songs)
        library.add(new Song("Jai Ho", "A.R. Rahman", "Slumdog Millionaire", "Motivation", 290));
        library.add(new Song("Kun Faya Kun", "A.R. Rahman", "Rockstar", "Spiritual", 430));
        library.add(new Song("Tum Tak", "A.R. Rahman", "Raanjhanaa", "Romantic", 300));
        library.add(new Song("Masakali", "A.R. Rahman", "Delhi 6", "Fun", 260));
        library.add(new Song("Rehna Tu", "A.R. Rahman", "Delhi 6", "Melody", 270));

        // 5. Lata Mangeshkar (5 songs)
        library.add(new Song("Lag Ja Gale", "Lata Mangeshkar", "Wo Kaun Thi", "Classic", 250));
        library.add(new Song("Ajeeb Dastan Hai Yeh", "Lata Mangeshkar", "Dil Apna Aur Preet Parai", "Melody", 265));
        library.add(new Song("Tere Bina Zindagi Se", "Lata Mangeshkar", "Aandhi", "Classic", 300));
        library.add(new Song("Pyar Kiya To Darna Kya", "Lata Mangeshkar", "Mughal-e-Azam", "Classic", 360));
        library.add(new Song("Aaja Piya Tohe Pyar Doon", "Lata Mangeshkar", "Baharon Ke Sapne", "Romantic", 280));
    
    }
    
    static void searchSongs() {
        System.out.println("\nSearch By:");
        System.out.println("1.Title");
        System.out.println("2.Artist");
        System.out.println("3.Genre");
        System.out.println("\nEnter your choice: ");

        int ch = sc.nextInt();
        sc.nextLine(); // clear buffer

        System.out.print("Enter keyword: ");
        String key = sc.nextLine().toLowerCase();

        boolean found = false;

        for (Song s : library) {
            if ((ch == 1 && s.title.toLowerCase().contains(key)) ||
                (ch == 2 && s.artist.toLowerCase().contains(key)) ||
                (ch == 3 && s.genre.toLowerCase().contains(key))) {

                System.out.println(s);
                found = true;
            }
        }

        if (!found)
            System.out.println("No song found");
    }
    
    static void filterByDuration() {
        System.out.println("Songs under 3 minutes:");

        boolean found = false;

        for (Song s : library) {
            if (s.duration < 180) { // 3 min = 180 sec
                System.out.println(s);
                found = true;
            }
        }

        if (!found)
            System.out.println("No songs under 3 minutes");
    }
    
}