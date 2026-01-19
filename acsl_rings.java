package ACSL;

import java.util.*;
import java.io.*;

public class acsl_rings {
    public static int getScore(String toss){
        Map<String, Integer> reg = new HashMap<>();
        reg.put("A", 1);
        reg.put("R", 1);
        reg.put("O", 3);
        reg.put("G", 3);
        reg.put("B", 6);

        Map<String, Integer> overlap = new HashMap<>();
        overlap.put("AO", 5);
        overlap.put("OA", 5);
        overlap.put("OB", 10);
        overlap.put("BO", 10);
        overlap.put("BG", 10);
        overlap.put("GB", 10);
        overlap.put("GR", 5);
        overlap.put("RG", 5);

        int score = 0;
        String[] tossList = toss.split(" ");

        for (String t : tossList){
            int bonus = 0;

            if(t.endsWith("+")){
                t = t.substring(0, t.length()-1);
                bonus = 2;
            }

            if(reg.containsKey(t)){
                score = score + reg.get(t) + bonus;
            } else if(overlap.containsKey(t)){
                score = score + overlap.get(t) + bonus;
            }
        }

        return score;
    }

    public static String getResult(int n, List<String> tosses) {
        List<int[]> scores = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int score = getScore(tosses.get(i));
            int tossCount = tosses.get(i).replace(" ", "").replace("+", "").length();
            scores.add(new int[]{i + 1, score, tossCount});
        }

        Collections.sort(scores, new Comparator<int[]>() {
            public int compare(int[] a, int[] b) {
                if (b[1] != a[1]) {
                    return b[1] - a[1];
                }
                return a[2] - b[2];
            }
        });


        StringBuilder output = new StringBuilder();
        for (int[] s : scores) {
            output.append(s[0]).append("-").append(s[1]).append(" ");
        }
        return output.toString().trim();
    }


    public static void main(String[] args) {
        int n = 3;
        List<String> results = new ArrayList<>();
        results.add("A R AO+");
        results.add("B+ GR OA B");
        results.add("G OB+");

        String output = getResult(n, results);
        System.out.println(output);
    }

}
