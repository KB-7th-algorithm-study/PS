// https://school.programmers.co.kr/learn/courses/30/lessons/132265
// [프로그래머스] 롤케이크 자르기 : Java
import java.util.*;

class Solution {
    public int solution(int[] topping) {
        // 토핑 종류를 카운팅하는 합배열을 2개(좌, 우) 만들고, 반복문으로 균등성 확인

        Set<Integer> toppingSetL = new HashSet<>();
        Set<Integer> toppingSetR = new HashSet<>();

        int n = topping.length;

        int[] sArrL = new int[n];
        int[] sArrR = new int[n];

        for (int i = 0; i < n; i++) {
            toppingSetL.add(topping[i]);
            sArrL[i] = toppingSetL.size();
        }
        for (int i = n - 1; i >= 0; i--) {
            toppingSetR.add(topping[i]);
            sArrR[i] = toppingSetR.size();
        }

        int answer = 0;

        for (int i = 0; i < n - 1; i++) {
            if (sArrL[i] == sArrR[i + 1]) {
                answer++;
            }
        }

        return answer;
    }
}