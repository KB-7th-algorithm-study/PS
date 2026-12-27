// https://school.programmers.co.kr/learn/courses/30/lessons/17686
// [프로그래머스] [3차] 파일명 정렬 : Java
import java.util.*;

class Solution {
    public String[] solution(String[] files) {
        // HEAD, NUMBER, TAIL
        // 1~, 1~5, 0~
        // 대소문자 구분 X

        Arrays.sort(files, (a, b) -> {
            int aNumIndex = getNumIndex(a);
            int aTailIndex = getTailIndex(a, aNumIndex);
            String aHead = a.substring(0, aNumIndex);
            int aNum = Integer.parseInt(a.substring(aNumIndex, aTailIndex));

            int bNumIndex = getNumIndex(b);
            int bTailIndex = getTailIndex(b, bNumIndex);
            String bHead = b.substring(0, bNumIndex);
            int bNum = Integer.parseInt(b.substring(bNumIndex, bTailIndex));

            int compareVal = aHead.compareToIgnoreCase(bHead);
            if (compareVal != 0) {
                return compareVal;
            }
            else {
                return Integer.compare(aNum, bNum);
            }
        });

        return files;
    }

    private int getNumIndex(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                return i;
            }
        }
        // 문제 조건상 unreachable
        return s.length();
    }

    private int getTailIndex(String s, int start) {
        int tracker = start;

        for (; tracker < s.length(); tracker++) {
            if (s.charAt(tracker) < '0' || s.charAt(tracker) > '9') {
                return tracker;
            }
            if (tracker - start == 5) {
                return tracker;
            }
        }

        return tracker;
    }
}