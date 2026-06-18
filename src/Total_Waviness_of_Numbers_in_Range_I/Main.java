package Total_Waviness_of_Numbers_in_Range_I;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		
		System.out.println("Output: " + solution(n1, n2));
		sc.close();;
	}
	
	public static int solution(int num1, int num2) {
		int count = 0;
		
		for(int i=num1;i<=num2;i++) {
			String num = String.valueOf(i);
			
			for(int j=1;j<num.length()-1;j++) {
				int n1 = num.charAt(j-1);
				int n2 = num.charAt(j);
				int n3 = num.charAt(j+1);
				
				if((n2 < n1 && n2 < n3) || (n2 > n1 && n2 > n3)) {
					count++;
				}
			}
		}
		
		return count;
	}
}
