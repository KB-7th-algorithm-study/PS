import java.util.*;

class Solution {
    public int solution(int[] topping) {
        //그냥 하면 시간초과 
        // 토핑을 오른쪽에서 왼쪽으로 하나씩 옮기는 방식
        //왼쪽 - 토핑 종류만 저장 (HashSet)
        //오른쪽 - 토핑 종류와 개수 저장 (HashMap)
        //종류 수 같을때 answer++
        
        int answer = 0;
        Set<Integer> left = new HashSet<>();
        Map<Integer, Integer> right = new HashMap<>();
        
        for(int num:topping){
            right.put(num, right.getOrDefault(num,0)+1);
        }
        
        for(int num:topping){
            left.add(num);
            right.put(num, right.get(num)-1);
            
            if(right.get(num) == 0){
                right.remove(num);
            }
            
            if(left.size()==right.size()){
                answer++;
            }
        }
        
        return answer;
    }
}