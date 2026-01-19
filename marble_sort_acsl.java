package ACSL;

import java.util.*;
import java.io.*;

public class marble_sort_acsl {
    public static String marblesSort(int n, String[] original) {
        int total = n + 2;
        int cap = n;
        // set up tubes as stacks
        Stack<Character>[] tubes = new Stack[total];
        for (int i = 0; i < total; i++) tubes[i] = new Stack<>();
        for (int i = 0; i < n; i++) {
            String s = original[i];
            for (int j = 0; j < s.length(); j++) {
                tubes[i].push(s.charAt(j));
            }
        }
        // two empty tubes at the end

        StringBuilder res = new StringBuilder();
        boolean moved;

        do {
            moved = false;
            // find empty tube
            int emptyIndex = -1;
            for (int i = 0; i < total; i++) {
                if (tubes[i].isEmpty()) {
                    emptyIndex = i;
                    break;
                }
            }
            if (emptyIndex != -1) {
                // count top colors
                int[] count = new int[128];
                for (int i = 0; i < total; i++) {
                    if (!tubes[i].isEmpty() && tubes[i].size() < cap) {
                        char c = tubes[i].peek();
                        count[c]++;
                    }
                }
                // find max color
                char pick = 0;
                int max = 0;
                for (char c = 'A'; c <= 'Z'; c++) {
                    if (count[c] > max) {
                        max = count[c];
                        pick = c;
                    }
                }
                if (max == 0) break;
                // move all pick from top to empty
                for (int i = 0; i < total; i++) {
                    if (!tubes[i].isEmpty() && tubes[i].peek() == pick) {
                        int c = 0;
                        while (!tubes[i].isEmpty() && tubes[i].peek() == pick && c < cap) {
                            tubes[emptyIndex].push(tubes[i].pop());
                            c++;
                            moved = true;
                        }
                        if (c > 0) res.append(i+1).append(emptyIndex+1).append(' ');
                    }
                }
            } else {
                // no empty, try first valid
                for (int i = 0; i < total && !moved; i++) {
                    if (tubes[i].isEmpty() || tubes[i].size() == cap) continue;
                    char top = tubes[i].peek();
                    int c = 0;
                    while (c < tubes[i].size() && tubes[i].get(tubes[i].size()-1-c) == top) c++;
                    for (int d = 1; d < total; d++) {
                        int j = (i + d) % total;
                        if (j == i) continue;
                        if (tubes[j].size() + c <= cap && (tubes[j].isEmpty() || tubes[j].peek() == top)) {
                            for (int k = 0; k < c; k++) {
                                tubes[j].push(tubes[i].pop());
                            }
                            res.append(i+1).append(j+1).append(' ');
                            moved = true;
                            break;
                        }
                    }
                }
            }
        } while (moved);

        // check win
        int done = 0;
        for (int i = 0; i < total; i++) {
            if (tubes[i].size() == cap) done++;
        }
        res.append(done == n ? "WON" : "LOST");
        return res.toString().trim();
    }

    public static void main(String[] args) {
        int n = 4;
        String[] arr = {"RGBY", "YYRB", "BYGG", "BRGR"};
        System.out.println(marblesSort(n, arr));
    }
}
