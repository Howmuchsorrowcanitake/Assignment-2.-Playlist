public class Main {
    public static void main(String[] args) {
        String myName = "Danara banana";

        System.out.println("=== Artists & songs ===");
        Artist ariana = new Artist("Ariana Grande", "pop", 2013);
        Artist billie = new Artist("Billie Eilish", "alt pop", 2017);

        Song santa = new Song("Santa Tell me", ariana, 185);
        Song intoYou = new Song("Into You", ariana, 300);
        Song nda = new Song("NDA", billie, 267);
        Song mySong = new Song(myName, billie, 248);

        System.out.println(ariana);
        System.out.println(billie);
        System.out.println(santa);
        System.out.println(intoYou);
        System.out.println(nda);
        System.out.println(mySong);
        System.out.println("Same artist object: " + (santa.getArtist() == intoYou.getArtist()));

        System.out.println("\n=== Invalid data ===");
        Artist badArtist = new Artist(" ", null, 1500);
        Song badSong = new Song(null, null, -67);
        System.out.println(badArtist);
        System.out.println(badSong);

        System.out.println("\n=== Two playlists ===");
        Playlist drive = new Playlist("Driving home", 10);
        Playlist lockIn = new Playlist("Locking in", 5);

        drive.add(santa);
        drive.add(intoYou);
        drive.add(mySong);

        lockIn.add(nda);
        lockIn.add(santa); // same object santa, not a new Song

        drive.playAll();
        drive.playAll();
        lockIn.playAll();

        santa.like();
        intoYou.like();
        nda.like();

        drive.printReport();
        lockIn.printReport();

        System.out.println("\n=== Shared song ===");
        System.out.println("Plays in Driving home: " + drive.get(0).getPlays());
        System.out.println("Plays in Locking in: " + lockIn.get(1).getPlays());
        System.out.println("Same object: " + (drive.get(0) == lockIn.get(1)));

        System.out.println("\n=== moveUp, remove, mostPlayed ===");
        System.out.println("moveUp(2): " + drive.moveUp(2));
        drive.printReport();

        Song removed = drive.remove(0);
        System.out.println("Removed: " + removed);
        drive.printReport();

        System.out.println("Most played: " + drive.mostPlayed());

        System.out.println("\n=== getSongs() returns a copy ===");
        Song[] copy = drive.getSongs();
        copy[0] = null;
        System.out.println("copy[0]: " + copy[0]);
        System.out.println("drive.get(0): " + drive.get(0));
    }
}