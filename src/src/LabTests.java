public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }
    public static void main(String[] args) {
        Artist artist = new Artist("Ariana Grande", "pop", 2013);
        Song song = new Song("Santa Tell Met", artist, 185);
        Song other = new Song("into You", artist, 300);

        check("artist toString", artist.toString().equals("Ariana Grande (pop, since 2013)"));
        check("duration 185 is 3:05", song.duration().equals("3:05"));
        song.play();
        song.play();
        check("two plays", song.getPlays() == 2);
        check("like after play", song.like());
        check("like rate is 0.5", song.likeRate() == 0.5);
        check("isActiveIn later year", artist.isActiveIn(2020));
        // boundary
        check("year 1900 is kept", new Artist("A", "pop", 1900).getDebutYear() == 1900);
        check("year 2026 is kept", new Artist("A", "pop", 2026).getDebutYear() == 2026);
        check("length 3600 is kept", new Song("S", artist, 3600).getSeconds() == 3600);
        check("length 3601 is unknown", new Song("S", artist, 3601).getSeconds() == 0);
        check("capacity 0 becomes 1", new Playlist("P", 0).getCapacity() == 1);
        check("capacity 101 becomes 100", new Playlist("P", 101).getCapacity() == 100);

        // invalid
        check("blank artist name", new Artist(" ", "pop", 2000).getName().equals("Unknown artist"));
        check("null title", new Song(null, artist, 100).getTitle().equals("Untitled"));
        check("unknown length text", new Song("S", artist, -1).duration().equals("-:--"));
        check("no like without play", !other.like());

        Playlist list = new Playlist("Test", 3);
        check("add song", list.add(song));
        check("duplicate is rejected", !list.add(song));
        check("null is rejected", !list.add(null));
        list.add(other);
        check("get bad index", list.get(5) == null);
        check("remove bad index", list.remove(-1) == null);
        check("moveUp(0) is false", !list.moveUp(0));
        check("moveUp(1) swaps", list.moveUp(1) && list.get(0) == other);
        check("total seconds", list.totalSeconds() == 485);
        check("most played", list.mostPlayed() == song);

        Song[] copy = list.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", list.get(0) == other);

        check("remove shifts songs", list.remove(0) == other && list.get(0) == song && list.getCount() == 1);
        check("empty playlist mostPlayed", new Playlist("E", 2).mostPlayed() == null);

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}



