import java.util.*;

class Solution {
    public int solution(int k, int[] tangerine) {
        int answer = 0;
        
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for(int i=0; i<tangerine.length; i++){
            int t = tangerine[i];
            map.put(t, map.getOrDefault(t, 0)+1);
        }
        
        List<Integer> list = new ArrayList<>(map.values());
        
        list.sort(Collections.reverseOrder());
        
        for(int count:list){
            k -= count;
            answer++;
            
            if(k<=0) break;
        }
        
        return answer;
    }
}