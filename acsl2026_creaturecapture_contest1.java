package ACSL;

import java.util.*;

public class acsl2026_creaturecapture_contest1 {
    public static void main(String[] args) {
        String input1 = "4D93  414D";
        String input2 = "A566  997A";
        String input3 = "F633  EAAD";

        String result = findCreature(input1, input2, input3);
        System.out.println(result);
    }
    public static String findCreature(String input1, String input2, String input3) {
        Set<String> pb1 = getLocations(input1);
        Set<String> pb2 = getLocations(input2);
        Set<String> pb3 = getLocations(input3);

        Set<String> intersection = new HashSet<>(pb1);
        intersection.retainAll(pb2);
        intersection.retainAll(pb3);

        if (intersection.size() == 1) {
            String location = intersection.iterator().next();
            return "(" + location.substring(0, 2) + "," + location.substring(2) + ")";
        }

        return ""; //big bad
    }

    public static Set<String> getLocations(String input) {
        Set<String> pb = new HashSet<>();

        String[] inParts = input.trim().split("\\s+");
        String guess = inParts[0];
        String distance = inParts[1];

        int gR = Integer.parseInt(guess.substring(0, 2), 16);
        int gC = Integer.parseInt(guess.substring(2, 4), 16);

        int dist1 = Integer.parseInt(distance.substring(0, 2), 16);
        int dist2 = Integer.parseInt(distance.substring(2, 4), 16);

        addLocation(pb, gR + dist1, gC + dist2);
        addLocation(pb, gR + dist1, gC - dist2);
        addLocation(pb, gR - dist1, gC + dist2);
        addLocation(pb, gR - dist1, gC - dist2);

        addLocation(pb, gR + dist2, gC + dist1);
        addLocation(pb, gR + dist2, gC - dist1);
        addLocation(pb, gR - dist2, gC + dist1);
        addLocation(pb, gR - dist2, gC - dist1);

        return pb;
    }

    public static void addLocation(Set<String> locations, int row, int col) {
        if (row >= 0 && row <= 255 && col >= 0 && col <= 255) {
            String location = String.format("%02X%02X", row, col);
            locations.add(location);
        }
    }
}
