import java.util.*;


class Solution {
    public String[] solution(String[] files) {
        
        return Arrays.stream(files)
            .map( file -> {
                String[] parts = file.split("(?<=\\D)(?=\\d)|(?<=\\d)(?=\\D)",3);
                String head = parts[0];
                String number = parts[1];
                String tail = parts.length > 2 ? parts[2] : "";
                
                if(number.length() > 5){
                    tail = number.substring(5) + tail;
                    number = number.substring(0,5);
                }
                
                return new String[] {head, number, tail};
            }
            )
            .sorted(Comparator
                   .comparing((String[] p) -> p[0].toLowerCase())
                   .thenComparingInt(p -> Integer.parseInt(p[1]) )
                   )
            .map(p-> p[0]+p[1]+p[2])
            .toArray(String[]::new);   
            
    }
}