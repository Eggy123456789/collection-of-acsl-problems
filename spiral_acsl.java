package ACSL;
import java.util.*;
import java.awt.Point;
public class spiral_acsl {

    public static int findManDist(String direction, int horiz, int vert, int M, int N) {
        if (direction.equals("inward")) {
            return inwardDist(horiz, vert, M, N);
        } else {
            return outwardDist(horiz, vert, M, N);
        }
    }

    public static int inwardDist(int horiz, int vert, int M, int N) {
        int[][] g = new int[vert][horiz];
        int top = 0;
        int bot = vert - 1;
        int left = 0;
        int right = horiz - 1;
        int rM=0;
        int cM=0;
        int rN=0;
        int cN=0;
        int v = 1;

        while (top <= bot && left <= right) {
            for (int c = left; c <= right; c++) {
                if (v == M) {
                    rM = top;
                    cM = c;
                }
                else if (v == N) {
                    rN = top;
                    cN = c;
                }
                g[top][c] = v++;
            }
            top++;

            for (int r = top; r <= bot; r++) {
                if(v == M) {
                    rM = r;
                    cM = right;
                }
                else if (v == N) {
                    rN = r;
                    cN = right;
                }
                g[r][right] = v++;
            }
            right--;

            if (top <= bot) {
                for (int c = right; c >= left; c--) {
                    if (v == M) {
                        rM = bot;
                        cM = c;
                    }
                    else if (v == N) {
                        rN = bot;
                        cN = c;
                    }
                    g[bot][c] = v++;
                }
                bot--;
            }

            if (left <= right) {
                for (int r = bot; r >= top; r--) {
                    if (v == M) {
                        rM = r;
                        cM = left;
                    }
                    else if (v == N) {
                        rN = r;
                        cN = left;
                    }
                    g[r][left] = v++;
                }
                left++;
            }
        }

        return Math.abs(rM - rN) + Math.abs(cM - cN);
    }

    public static int outwardDist(int W, int H, int M, int N) {
        int max = Math.max(M, N);

        int r = 0, c = W;

        int[] dx = {1, 0, -1,  0};
        int[] dy = {0, 1,  0, -1};
        int dir = 0;

        Set<Point> visited = new HashSet<>();
        int rM = 0, cM = 0, rN = 0, cN = 0;

        // Place “1”
        visited.add(new Point(r, c));
        if (1 == M) { rM = r; cM = c; }
        if (1 == N) { rN = r; cN = c; }

        for (int v = 2; v <= max; v++) {
            int nr = r + dy[dir], nc = c + dx[dir];

            if ((nr >= 0 && nr < H && nc >= 0 && nc < W)
                    || visited.contains(new Point(nr, nc))) {
                dir = (dir + 1) % 4;
                nr = r + dy[dir];
                nc = c + dx[dir];
            }

            visited.add(new Point(nr, nc));
            if      (v == M) { rM = nr; cM = nc; }
            else if (v == N) { rN = nr; cN = nc; }

            // advance
            r = nr;
            c = nc;
        }

        return Math.abs(rM - rN) + Math.abs(cM - cN);
    }


    public static void main(String[] args) {
        System.out.println(findManDist("outward", 3, 4, 2, 55));
        System.out.println(findManDist("outward", 4, 2, 10, 60));
    }
}
