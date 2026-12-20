class Solution {
    public String solution(int n, int t, int m, int p) {

        String all = "";
        int num = 0;

        while (all.length() < t * m) {

            all += Integer.toString(num, n).toUpperCase();
            num++;
        }

        String answer = "";

        for (int i = p - 1; answer.length() < t; i += m) {
            answer += all.charAt(i);
        }

        return answer;
    }
}
