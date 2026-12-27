// https://acmicpc.net/problem/5568
// [백준] 카드 놓기 : Java
import java.util.*;

public class Main {
    private static int n;
    private static int k;
    private static String[] numbers;
    private static boolean[] visited;
    private static Set<Integer> uniqueNumbers;

    public static void main(String[] args) {
        // 숫자 n개 중 k개를 선택해서 나열하기
        // Set을 활용해서 만들 수 있는 숫자들 저장

        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        numbers = new String[n];
        visited = new boolean[n];
        uniqueNumbers = new HashSet<>();

        for (int i = 0; i < n; i++) {
            numbers[i] = sc.next();
        }

        dfs(0, "");

        System.out.println(uniqueNumbers.size());
    }

    private static void dfs(int depth, String curNum) {
        if (depth == k) {
            uniqueNumbers.add(Integer.parseInt(curNum.toString()));
            return;
        }

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                visited[i] = true;
                dfs(depth + 1, curNum + numbers[i]);
                visited[i] = false;
            }
        }
    }
}


