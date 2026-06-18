package Minimum_Cost_of_Buying_Candies_With_Discount;

import java.util.Arrays;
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
		Arrays.sort(arr);
		
		int cost = 0;
		for(int i=arr.length-1;i>-0;i-=3) {
			cost += arr[i];
			
			if(i-1 >= 0) {
				cost += arr[i-1];
			}
		}
		
		return cost;
		
	}
}
