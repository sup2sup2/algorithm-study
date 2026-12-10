

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	
	static int n, m;
	
	static int[][] map;
	static boolean[][] visited;
	
	
	static int[] dx = {0, 0, -1, 1};
	static int[] dy = {-1, 1, 0, 0};
	
	
    public static void main(String[] args) throws Exception {
    
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	StringTokenizer st = new StringTokenizer(br.readLine());
    	
    	n = Integer.parseInt(st.nextToken());
    	m = Integer.parseInt(st.nextToken());
    	
    	map = new int[n][m];
    	
    	for(int i = 0; i < n; i++) {
    		String s = br.readLine();
    		for(int j = 0; j < m; j++) {
    			
    			int num = s.charAt(j)-'0';
    			
    			map[i][j] = num;
    			
    		}
    	}
    	
    	visited = new boolean[n][m];
    	
    	Queue<int[]> q = new ArrayDeque<>();
    	
    	q.offer(new int[] {0, 0, 1});
    	
    	visited[0][0] = true;
    	
    	int ans = Integer.MAX_VALUE;
    	
    	while(!q.isEmpty()) {
    		
    		int[] arr = q.poll();
    		
    		int curX = arr[0];
    		int curY = arr[1];
    		int curCnt = arr[2];
    		
    		if(curX == n-1 && curY == m-1) {
    			if(ans > curCnt) {
    				ans = curCnt;
    			}
    		}
    		
    		for(int i = 0; i < 4; i++) {
    			
    			int fx = curX + dx[i];
    			int fy = curY + dy[i];
    			
    			if(fx < 0 || fx >= n || fy < 0 || fy >= m) continue;
    			if(map[fx][fy] == 0 || visited[fx][fy]) continue;
    			
    			visited[fx][fy] = true;
    			q.offer(new int[] {fx, fy, curCnt+1});
    			
    		}
    	}
    	
    	System.out.println(ans);
    	
    }
}