package Weighted_Word_Mapping;

public class Main {
	public static void main(String[] args) {
		String[] words = {"abcd","def","xyz"};
		int[] weights = {5,3,12,14,1,2,3,2,10,6,6,9,7,8,7,10,8,9,6,9,9,8,3,7,7,2};
		
		Main m = new Main();
		System.out.println(m.mapWordWeights(words, weights));
	}
	
	public String mapWordWeights(String[] words, int[] weights) {
		StringBuilder sb = new StringBuilder();
		
		for(String str: words) {
			int count = 0;
			
			for(char ch: str.toCharArray()) {
				int index = ch - 'a';
				int we = weights[index];
				count += we;
			}
			
			count = count % 26;
			
			int idx = 26 - count-1;
			sb.append((char)(idx + 'a'));
		}
		
		return sb.toString();
	}
}
