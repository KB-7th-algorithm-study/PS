// 퇴사
import java.io.*;
import java.util.*;

// N이 작아서 브루트포스로 가능
public class Main {
    public static int dfs(int[] Ti, int[] Pi, int day, int pay){

        int max = pay;
        for (int i = day; i < Ti.length; i++){

            if (i + Ti[i] - 1 <= Ti.length - 1 ){
                max = Math.max(max, dfs(Ti, Pi,i + Ti[i], pay + Pi[i]));
            }
        }

        return max;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int[] Pi =  new int[N + 1];
        int[] Ti = new int[N + 1];
        boolean[] check = new boolean[N + 1];

        for (int i = 1; i <= N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int T = Integer.parseInt(st.nextToken());
            int P = Integer.parseInt(st.nextToken());

            Ti[i] = T;
            Pi[i] = P;
        }

        System.out.println(dfs(Ti,Pi,1,0));
    }
}
