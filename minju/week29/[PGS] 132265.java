import java.util.*;

class Solution {
    public int solution(int[] topping) {

        Map<Integer, Integer> rightMap = new HashMap<>();

        // 처음에는 전부 오른쪽에 있다고 생각
        for (int i = 0; i < topping.length; i++) {
            int now = topping[i];

            rightMap.put(now, rightMap.getOrDefault(now, 0) + 1);
        }

        Set<Integer> leftSet = new HashSet<>();

        int answer = 0;

        for (int i = 0; i < topping.length - 1; i++) {

            int now = topping[i];

            // 하나씩 왼쪽으로 넘기기
            leftSet.add(now);

            rightMap.put(now, rightMap.get(now) - 1);

            if (rightMap.get(now) == 0) {
                rightMap.remove(now);
            }

            // 종류 개수가 같으면 공평하게 자른 것
            if (leftSet.size() == rightMap.size()) {
                answer++;
            }
        }

        return answer;
    }
}
