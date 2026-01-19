package ACSL;

import java.util.*;

public class findcyclesw {
    public static void main(String[] args){
        String input = "XA 5 AG 1 GX 6 AM 9 MA 6 MG 4 ZM 3 GZ 2";
        Scanner in = new Scanner(input);
        Scanner sc = new Scanner(System.in);

        // n is the number of vertices
        // m is the number of edges
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] adjMat = new int[n + 1][n + 1];
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            adjMat[u][v] = 1;
            adjMat[v][u] = 1;
            // for a directed graph with an edge pointing
            // from u to v,we just assign adjMat[u][v] as 1
        }

    }
}
