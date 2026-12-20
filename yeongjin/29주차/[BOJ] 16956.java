import java.io.*;
import java.util.*;

public class Main {
    static int[] dy = {-1, 0, 1, 0};
    static int[] dx = {0, 1, 0, -1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());

        char[][] m = new char[r][c];
        for (int i = 0; i < r; i++) {
            m[i] = br.readLine().toCharArray();
        }

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (m[i][j] == 'W') {
                    for (int d = 0; d < 4; d++) {
                        int ny = i + dy[d];
                        int nx = j + dx[d];

                        if (ny < 0 || ny >= r || nx < 0 || nx >= c) continue;

                        if (m[ny][nx] == 'S') {
                            System.out.println(0);
                            return;
                        }
                        if (m[ny][nx] == '.') {
                            m[ny][nx] = 'D';
                        }
                    }
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(1).append('\n');
        for (int i = 0; i < r; i++) {
            sb.append(m[i]).append('\n');
        }
        System.out.print(sb);
    }
}
