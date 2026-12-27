import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        long m = Long.parseLong(st.nextToken());

        long[] tree = new long[n];
        long maxTree = 0;

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {
            tree[i] = Long.parseLong(st.nextToken());

            if (tree[i] > maxTree) {
                maxTree = tree[i];
            }
        }

        long start = 0;
        long end = maxTree;
        long answer = 0;

        while (start <= end) {

            long cut = (start + end) / 2;
            long treeSum = 0;

            for (int i = 0; i < n; i++) {
                if (tree[i] > cut) {
                    treeSum += tree[i] - cut;
                }
            }

            if (treeSum >= m) {
                answer = cut;
                start = cut + 1;
            }
            else {
                end = cut - 1;
            }
        }

        System.out.println(answer);
    }
}
