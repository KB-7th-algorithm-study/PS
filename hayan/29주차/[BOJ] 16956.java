import java.io.*;
import java.util.*;

public class Main {
	static char[][] arr;
	static int[] dx = {1,-1,0, 0};
	static int[] dy = {0,0,1,-1};

	public static void main(String[] args) throws IOException {
		//늑대기준 상하좌우 확인
		//인접한 곳에 양이 있으면 0
		//없으면 1 출력하고 .인 부분 다 D로 변경 
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int R = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());
        
        arr = new char[R][C];
        
        for(int i=0; i<R; i++) {
        	arr[i] = br.readLine().toCharArray();
        }
        
        int answer = 1;
        for(int i=0; i<R; i++) {
        	for(int j=0; j<C; j++) {
        		if(arr[i][j] == 'W') {
        			if(!solve(i, j, R, C)) {
        				System.out.println("0");
        				return;
        			}
        		}else if(arr[i][j] == '.') {
        			arr[i][j] = 'D';
        		}
        	}
        }
        
        System.out.println(1);
        for(int i=0; i<R; i++) {
        	System.out.println(arr[i]);
        }
        
        

	}
	public static boolean solve(int x, int y, int R, int C) {
		for(int i=0; i<4; i++) {
			int nx = x+dx[i];
			int ny = y+dy[i];
			
			if(nx<0 || nx >= R || ny <0 || ny >=C) {
				continue;
			}
			
			if(arr[nx][ny]=='S') {
				return false;
			}
		}
		return true;
	}

}
