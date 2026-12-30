

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main
{	
	static int n;
	
	static int[] numbers;
	static char[] operators;
	static long best = Long.MIN_VALUE;
	
	public static void dfs(int i, long acc) {
		
		if(i == operators.length) {
			best = Math.max(best, acc);
			return;
		}
		
		dfs(i + 1, calculate(acc, operators[i], numbers[i+1]));
		
		if(i+1 < operators.length) {
			long grouped = calculate(numbers[i+1], operators[i+1], numbers[i + 2]);
			dfs(i+2, calculate(acc, operators[i], grouped));
		}
		
	}
	
	public static long calculate(long left, char operator, long right) {
		long cal = 0;
		switch (operator) {
			case '+':
				cal = left + right;
				break;
			case '-':
				cal = left - right;
				break;
			case '*':
				cal = left * right;
				break;
		}
		
		return cal;
		
	}
	
	public static void main(String args[]) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		n = Integer.parseInt(br.readLine());
		
		String expression = br.readLine();
		
		numbers = new int[n/2 + 1];
		operators = new char[n/2];
		
		for(int i = 0; i < n; i++) {
			if(i % 2 == 0) {
				numbers[i / 2] = expression.charAt(i) - '0';
			}
			else {
				operators[i / 2] = expression.charAt(i);
			}
		}
		
		dfs(0, numbers[0]);
		System.out.println(best);
		
		
	}
}