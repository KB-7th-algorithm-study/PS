import java.util.*;

class Solution {
    public int solution(int k, int[] tangerine) {

        Map<Integer, Integer> countMap = new HashMap<>();

        // 크기별 개수 세기
        for (int i = 0; i < tangerine.length; i++) {
            int now = tangerine[i];

            countMap.put(now, countMap.getOrDefault(now, 0) + 1);
        }

        List<Integer> countList = new ArrayList<>();

        for (int key : countMap.keySet()) {
            countList.add(countMap.get(key));
        }

        // 개수 많은 종류부터 뽑아야 종류 수가 최소
        countList.sort(Collections.reverseOrder());

        int count = 0;
        int result = 0;

        for (int i = 0; i < countList.size(); i++) {
            count += countList.get(i);
            result++;

            if (count >= k) {
                break;
            }
        }

        return result;


        /*

        Arrays.sort(tangerine);

        List<Integer> list = new ArrayList<>();

        int same = 1;

        for (int i = 1; i < tangerine.length; i++) {

            if (tangerine[i] == tangerine[i - 1]) {
                same++;
            }
            else {
                list.add(same);
                same = 1;
            }
        }

        list.add(same);

        list.sort(Collections.reverseOrder());

        int sum = 0;
        int answer = 0;

        for (int num : list) {
            sum += num;
            answer++;

            if (sum >= k) break;
        }

        return answer;
        */
    }
}
