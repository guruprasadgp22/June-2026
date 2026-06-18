package Angle_Between_Hands_of_a_Clock;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Main m = new Main();
		Scanner sc = new Scanner(System.in);
		int hour = sc.nextInt();
		int minutes = sc.nextInt();
		System.out.println("Output: " + m.angleClock(hour, minutes));
		sc.close();
	}
	
	public double angleClock(int hour, int minutes) {
		double hourAngle = (hour % 12) * 30 + minutes * 0.5;
		double minutesAngle = minutes * 6;
		double diff = Math.abs(minutesAngle - hourAngle);
		return Math.min(360 - diff, diff);
	}
}
