package Maximum_Total_Subarray_Value_I;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[sc.nextInt()];
		for(int i=0;i<arr.length;i++) {
			arr[i] = sc.nextInt();
		}
		int k = sc.nextInt();
		
		System.out.println("Output: " + maxTotalValue(arr, k));
		sc.close();
	}
	
	public static long maxTotalValue(int[] nums, int k) {
		int min = Integer.MAX_VALUE;
		int max = Integer.MIN_VALUE;
		
		for(int ele: nums) {
			min = Math.min(min, ele);
			max = Math.max(ele, max);
		}
		
		return (long)k*(max-min);
	}
}
