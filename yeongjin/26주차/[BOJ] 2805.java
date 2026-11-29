import java.util.*;
import java.io.*;


public class Main{
    public static void main(String[] args)throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        long M = Long.parseLong(st.nextToken());
        int[] arr = new int[N];
       
        
        int right = 0;
        int left = 0;
        
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            if (arr[i] > right) {
                right = arr[i];
            }
        }
        
        int answer = 0;
        
        while(left <= right){
            int mid = left +(right-left)/2;
            long sum = 0;
            for(int i : arr){
                if(i - mid >0 ){
                    sum += i-mid;
                }
            }
            if(sum >= M){
                answer = mid;
                left = mid+1;
            }else{
                right =mid -1;                
            }
        }
        
        System.out.println(answer);
  
    }
}