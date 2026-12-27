import java.util.*;

class Solution {
    public String[] solution(String[] files) {
        Arrays.sort(files, (a,b) -> {
                int idx = 0;
                String a_head = "";
                while(idx < a.length() && !Character.isDigit(a.charAt(idx))){
                    a_head += a.charAt(idx++);
                }
                String a_number = "";
                while(idx < a.length() && Character.isDigit(a.charAt(idx))){
                    a_number += a.charAt(idx++);
                }
                int a_num = Integer.parseInt(a_number);

                idx = 0;
                String b_head = "";
                while(idx < b.length() && !Character.isDigit(b.charAt(idx))){
                    b_head += b.charAt(idx++);
                }
                String b_number = "";
                while(idx < b.length() && Character.isDigit(b.charAt(idx))){
                    b_number += b.charAt(idx++);
                }
                int b_num = Integer.parseInt(b_number);

                if (!a_head.toLowerCase().equals(b_head.toLowerCase())){
                    return a_head.compareToIgnoreCase(b_head);
                }

                return Integer.compare(a_num, b_num);
            }
        );

        return files;
    }
}
