package Find_the_Highest_Altitude;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[sc.nextInt()];
		for(int i=0;i<arr.length;i++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Output: " + solution(arr));
		sc.close();
	}
	
	public static int solution(int[] arr) {
		int current = 0;
		int max = 0;
		for(int ele: arr) {
			current = current + ele;
			max = Math.max(current, max);
		}
		
		return max;
	}
}
