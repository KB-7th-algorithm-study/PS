import java.util.*;

class Solution {
    public int solution(int k, int[] tangerine) {
        int answer = 0;
        
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        
        Arrays.sort(tangerine);
        int prevSize = tangerine[0];
        int count = 0;
        
        
        for(int size : tangerine){
            if(size == prevSize){
              count++;  
            }else{
                pq.add(count);
                prevSize = size;
                count = 1;
            }
        }
        pq.add(count);
        
        while(k > 0 && !pq.isEmpty()){
            k -= pq.poll();
            answer++;
        }
        
        return answer;
    }
}