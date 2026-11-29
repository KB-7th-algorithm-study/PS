class Solution {
    int solution(int[][] land) {

        for (int i = 1; i < land.length; i++) {

            for (int j = 0; j < 4; j++) {

                int max = 0;

                for (int k = 0; k < 4; k++) {

                    // 같은 열은 연속으로 못 밟음
                    if (j == k) continue;

                    max = Math.max(max, land[i - 1][k]);
                }

                land[i][j] += max;
            }
        }

        int result = 0;

        for (int i = 0; i < 4; i++) {
            result = Math.max(result, land[land.length - 1][i]);
        }

        return result;


        /*

        int[][] dp = new int[land.length][4];

        for (int i = 0; i < 4; i++) {
            dp[0][i] = land[0][i];
        }

        for (int i = 1; i < land.length; i++) {

            for (int j = 0; j < 4; j++) {

                for (int k = 0; k < 4; k++) {

                    if (j == k) continue;

                    dp[i][j] = Math.max(
                        dp[i][j],
                        dp[i - 1][k] + land[i][j]
                    );
                }
            }
        }

        int answer = 0;

        for (int i = 0; i < 4; i++) {
            answer = Math.max(answer, dp[land.length - 1][i]);
        }

        return answer;
        */
    }
}
