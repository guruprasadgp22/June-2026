package Left_and_Right_Sum_Differences;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[sc.nextInt()];
		for(int i=0;i<arr.length;i++) {
			arr[i] = sc.nextInt();
		}
		
		arr = leftRightSumDiff(arr);
		
		for(int ele: arr) {
			System.out.print(ele + " ");
		}
		
		sc.close();
	}
	
	public static int[] leftRightSumDiff(int[] arr) {
		int n = arr.length;
		int leftSum[] = new int[n];
		int rightSum[] = new int[n];
		
		for(int i=1;i<n;i++) {
			leftSum[i] = leftSum[i-1] + arr[i-1];
		}
		
		for(int i=n-2;i>=0;i--) {
			rightSum[i] = rightSum[i+1] + arr[i+1];
		}
		
		for(int i=0;i<n;i++) {
			rightSum[i] = Math.abs(rightSum[i] - leftSum[i]);
		}
		
		return rightSum;
	}
}
