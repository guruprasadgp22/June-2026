package Process_String_with_Special_Operations_I;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		Main m = new Main();
		System.out.println("Output: " + m.processStr(str));
		sc.close();
	}
	
	public String processStr(String s) {
		StringBuilder sb = new StringBuilder();
		
		for(char ch: s.toCharArray()) {
			if(ch == '*' && sb.length() > 0) {
				sb.deleteCharAt(sb.length()-1);
			} else if(ch == '#' && sb.length() > 0) {
				sb.append(sb);
			} else if(ch == '%' && sb.length() > 0) {
				sb.reverse();
			} else if(ch != '*' && ch != '#' && ch != '%') {
				sb.append(ch);
			}
		}
		
		return sb.toString();
	}
}
