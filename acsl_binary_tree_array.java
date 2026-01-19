package ACSL;

import java.util.*;
import java.io.*;

public class acsl_binary_tree_array {
    public static String analyzeTree(String word) {
        int n = word.length();
        if (n == 0) return "0 0 0 0 0";

        char[] keys = new char[n];
        int[] left  = new int[n];
        int[] right = new int[n];
        Arrays.fill(left,  -1);
        Arrays.fill(right, -1);

        keys[0] = word.charAt(0);

        for (int i = 1; i < n; i++) {
            char c = word.charAt(i);
            keys[i] = c;
            int pos = 0;
            while (true) {
                if (c <= keys[pos]) {
                    if (left[pos] == -1) {
                        left[pos] = i;
                        break;
                    } else {
                        pos = left[pos];
                    }
                } else {
                    if (right[pos] == -1) {
                        right[pos] = i;
                        break;
                    } else {
                        pos = right[pos];
                    }
                }
            }
        }

        int[] depths = new int[n];
        computeDepths(0, 0, left, right, depths);

        int   onlyLeft  = 0;
        int   onlyRight = 0;
        int   leaves    = 0;
        long  IPL        = 0;
        long  EPL        = 0;

        for (int i = 0; i < n; i++) {
            boolean hasL = left[i]  != -1;
            boolean hasR = right[i] != -1;

            if (hasL && !hasR) onlyLeft++;
            if (!hasL && hasR) onlyRight++;
            if (!hasL && !hasR) leaves++;

            IPL += depths[i];
            if (!hasL) EPL += depths[i] + 1;
            if (!hasR) EPL += depths[i] + 1;
        }

        return String.format("%d %d %d %d %d",
                onlyLeft, onlyRight, leaves, IPL, EPL);
    }

    public static void computeDepths(int idx, int depth,
                                      int[] left, int[] right,
                                      int[] depths) {
        if (idx == -1) return;
        depths[idx] = depth;
        if (left[idx] != -1)  computeDepths(left[idx],  depth + 1, left, right, depths);
        if (right[idx] != -1) computeDepths(right[idx], depth + 1, left, right, depths);
    }

    public static void main(String[] args) {
        System.out.println(analyzeTree("MICKEYMOUSE"));
        System.out.println(analyzeTree("PETERPAN"));
    }
}
