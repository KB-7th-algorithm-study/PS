// https://school.programmers.co.kr/learn/courses/30/lessons/17687
// [프로그래머스] [3차] n진수 게임 : Java
import java.util.*;

class Solution {
    private final Map<Integer, Character> overTenMap =
            Map.of(10, 'A', 11, 'B', 12, 'C', 13, 'D', 14, 'E', 15, 'F');

    public String solution(int n, int t, int m, int p) {
        // 16진법 기준으로 생각해보기
        // 17, 18, 19, 20, 21, 22, ... -> 11, 12, 13, 14, 15, 16, ...
        // m * t 번째 숫자까지 계산해서 반환하기
        // 튜브가 m명중 p번째라면 -> m * i + (p-1) 에 해당하는 숫자를 t번 추가해서 반환

        StringBuilder db = new StringBuilder();
        StringBuilder answer = new StringBuilder();

        int num = 0;

        while (db.length() < m * t) {
            db.append(convertToNBase(num, n));
            num++;
        }

        for (int i = 0; i < t; i++) {
            int tubePos = m * i + (p - 1);
            answer.append(db.charAt(tubePos));
        }

        return answer.toString();
    }

    private String convertToNBase(int num, int n) {
        if (num == 0) {
            return "0";
        }

        StringBuilder sb = new StringBuilder();

        while (num > 0) {
            int remain = num % n;

            if (remain >= 10) {
                sb.append(overTenMap.get(remain));
            }
            else {
                sb.append(remain);
            }

            num /= n;
        }

        return sb.reverse().toString();
    }
}