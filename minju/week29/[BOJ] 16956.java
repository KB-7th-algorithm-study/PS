import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());

        char[][] map = new char[r][c];

        for (int i = 0; i < r; i++) {
            map[i] = br.readLine().toCharArray();
        }

        int[] dy = {1, -1, 0, 0};
        int[] dx = {0, 0, 1, -1};

        boolean possible = true;

        // 늑대 주변에 양이 바로 있는지만 확인
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {

                if (map[i][j] != 'W') continue;

                for (int k = 0; k < 4; k++) {
                    int ny = i + dy[k];
                    int nx = j + dx[k];

                    if (ny < 0 || ny >= r || nx < 0 || nx >= c) continue;

                    if (map[ny][nx] == 'S') {
                        possible = false;
                    }
                }
            }
        }

        if (!possible) {
            System.out.println(0);
            return;
        }

        // 빈칸은 그냥 전부 울타리로 막아버리기
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (map[i][j] == '.') {
                    map[i][j] = 'D';
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        sb.append(1).append('\n');

        for (int i = 0; i < r; i++) {
            sb.append(map[i]).append('\n');
        }

        System.out.print(sb);
    }
}
