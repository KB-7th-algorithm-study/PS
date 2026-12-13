// https://school.programmers.co.kr/learn/courses/30/lessons/148652
// [프로그래머스] 유사 칸토어 비트열 : Java

class Solution {
    public int solution(int n, long l, long r) {
        // 0: 1
        // 1: 11011
        // 2: 1101111011000001101111011
        // ...

        // 0이 나오는 위치가 중요한가?
        // 3
        // 3, 8, 11~15, 18, 23
        // 3, 8, 11~15, 18, 23, 28, 33, 36~40, 43, 48, 51~75, ...

        // 진법 문제인가? -> 10진수를 5진수로 바꾸는 경우
        // 0 1 2 3 4
        // 10(5) 11 12 13 14
        // 20(10) 21 22 23 24
        // 30(15)
        // ...
        // 200(50) 201 ...
        // 210(55)
        // ...
        // 300(75)
        // ...

        // 구간의 길이는 최대 1000만 -> 완전탐색으로 판별 가능할 듯?
        // 각 인덱스에서 1을 뺀 숫자를 5진수로 바꿨을 때 2가 존재하면 0, 아니면 1

        int answer = 0;

        for (long i = l; i <= r; i++) {
            long target = i - 1;
            boolean isZero = false;

            while (target > 0) {
                if (target % 5 == 2) {
                    isZero = true;
                    break;
                }
                target /= 5;
            }

            if (isZero) {
                continue;
            }

            answer++;
        }

        return answer;
    }
}