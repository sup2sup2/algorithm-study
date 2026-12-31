
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main
{	
	static int n;
	static int[][] map;
	static int cnt;
	
	public static void hor(int x, int y) {
		
		if(x == n-1 && y == n-1) {
			cnt++;
			return;
		}
		
		
		if(y+1 < n && map[x][y+1] != 1) {
			hor(x, y+1);
			if(x+1 < n && map[x+1][y+1] != 1 && map[x+1][y] != 1 && map[x][y+1] != 1) {
				dia(x+1, y+1);
			}
		}
		
	
	}
	public static void ver(int x, int y) {
		if(x == n-1 && y == n-1) {
			cnt++;
			return;
		}
		
		if(x+1 < n && map[x+1][y] != 1) {
			ver(x+1, y);
			if(y+1 < n && map[x+1][y+1] != 1 && map[x+1][y] != 1 && map[x][y+1] != 1) {
				dia(x+1, y+1);
			}
		}
		
	}
	public static void dia(int x, int y) {
		
		if(x == n-1 && y == n-1) {
			cnt++;
			return;
		}
		
		if(y+1 < n && map[x][y+1] != 1) {
			hor(x, y+1);
		}
		if(x+1 < n && map[x+1][y] != 1) {
			ver(x+1, y);
		} 
		if(x +1 < n && y +1 < n && map[x+1][y+1] != 1 && map[x+1][y] != 1 && map[x][y+1] != 1) {
			dia(x+1, y+1);
		}
		
	}
	
	public static void main(String args[]) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		n = Integer.parseInt(br.readLine());
		
		map = new int[n][n];
		
		for(int i = 0; i < n; i++) {
			st = new StringTokenizer(br.readLine());
			for(int j = 0; j < n; j++) {
				map[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		
		cnt = 0;
		
		hor(0, 1);

		
		System.out.println(cnt);
		
	}
}