package Maximum_Number_of_Balloons;

import java.util.HashMap;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		
		System.out.println("output: " + maxNumberOfBalloons(str));
		sc.close();
	}
	
    public static int maxNumberOfBalloons(String text) {
    	HashMap<Character, Integer> map = new HashMap<>();
    	for(char ch: text.toCharArray()) {
    		map.put(ch, map.getOrDefault(ch, 0)+1);
    	}
    	
    	int b = map.getOrDefault('b', 0);
    	int a = map.getOrDefault('a', 0);
    	int l = map.getOrDefault('l', 0)/2;
    	int o = map.getOrDefault('o', 0)/2;
    	int n = map.getOrDefault('n', 0);
    	
    	return Math.min(b, Math.min(a, Math.min(l, Math.min(o, n))));
    }
}
