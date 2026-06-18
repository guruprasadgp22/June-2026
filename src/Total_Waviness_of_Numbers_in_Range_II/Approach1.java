package Total_Waviness_of_Numbers_in_Range_II;

public class Approach1 {
	public long solution(long num1, long num2) {
		long ans = 0;
		
		for(long i = num1; i<=num2; i++) {
			ans += getWavis(i);
		}
		
		return ans;
	}

	private long getWavis(long num) {
		String str = String.valueOf(num);
		int count = 0;
		
		if(str.length() < 3) {
			return 0;
		}
		
		for(int i=1;i<str.length()-1;i++) {
			int n1 = str.charAt(i-1);
			int n2 = str.charAt(i);
			int n3 = str.charAt(i+1);
			
			if((n1 < n2 && n2 > n3) || (n1 > n2 && n3 > n2)) {
				count++;
			}
		}
		
		return count;
	}
}
