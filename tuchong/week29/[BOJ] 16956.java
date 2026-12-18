// https://acmicpc.net/problem/16956
// [백준] 늑대와 양 : Java
import java.util.*;
import java.io.*;

public class Main {
    private static int R;
    private static int C;
    private static final int[] dr = {0, 1, 0, -1};
    private static final int[] dc = {1, 0, -1, 0};
    private static char[][] board;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());

        board = new char[R][];
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < R; i++) {
            board[i] = br.readLine().toCharArray();

            for (int j = 0; j < C; j++) {
                if (board[i][j] == '.') {
                    board[i][j] = 'D';
                }
            }
            sb.append(board[i]).append('\n');
        }

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                if (board[i][j] == 'W' && !checkBorders(i, j)) {
                    System.out.println(0);
                    return;
                }
            }
        }

        System.out.println(1);
        System.out.print(sb);
    }

    private static boolean checkBorders(int row, int col) {
        for (int i = 0; i < 4; i++) {
            int nr = row + dr[i];
            int nc = col + dc[i];

            if (nr >= R || nr < 0 || nc >= C || nc < 0) {
                continue;
            }

            if (board[nr][nc] == 'S') {
                return false;
            }
        }

        return true;
    }
}