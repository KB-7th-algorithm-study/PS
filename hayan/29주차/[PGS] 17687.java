class Solution {
    public String solution(int n, int t, int m, int p) {
        String str = "";
        String answer = "";
        
        //n진법 변환 문자열 만들기
        int num =0;
        while(str.length() < t*m){
            str += Integer.toString(num, n).toUpperCase();
            num++;
        }
        
        //튜브 말해야하는 문자 추출
        //p-1 이 튜브의 첫번째 인덱스 + m만큼 이동
        for(int i=0; i<t; i++){
            answer += str.charAt(p-1+i*m);
        }
        
        return answer;
    }
}