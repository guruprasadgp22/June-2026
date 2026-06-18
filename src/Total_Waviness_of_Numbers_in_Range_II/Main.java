package Total_Waviness_of_Numbers_in_Range_II;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    static String num;
    static long[][][][][] dpCount;
    static long[][][][][] dpWave;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n1 = sc.nextLong();
        long n2 = sc.nextLong();

        System.out.println("Output: " + solution(n1, n2));
        
        Approach1 ap1 = new Approach1();
        System.out.println("Output: " + ap1.solution(n1, n2));

        sc.close();
    }

    public static long solution(long num1, long num2) {
        return solve(num2) - solve(num1 - 1);
    }

    private static long solve(long n) {
        if (n < 0) {
            return 0;
        }

        num = String.valueOf(n);
        int len = num.length();

        dpCount = new long[len][11][11][2][2];
        dpWave = new long[len][11][11][2][2];

        for (long[][][][] a : dpCount) {
            for (long[][][] b : a) {
                for (long[][] c : b) {
                    for (long[] d : c) {
                        Arrays.fill(d, -1);
                    }
                }
            }
        }

        for (long[][][][] a : dpWave) {
            for (long[][][] b : a) {
                for (long[][] c : b) {
                    for (long[] d : c) {
                        Arrays.fill(d, -1);
                    }
                }
            }
        }

        return getWave(0, 10, 10, 1, 0);
    }

    private static long getCount(int pos, int prev2, int prev1,
                                 int tight, int started) {

        if (pos == num.length()) {
            return 1;
        }

        if (dpCount[pos][prev2][prev1][tight][started] != -1) {
            return dpCount[pos][prev2][prev1][tight][started];
        }

        int limit = (tight == 1) ? num.charAt(pos) - '0' : 9;

        long ways = 0;

        for (int digit = 0; digit <= limit; digit++) {

            int nextTight = (tight == 1 && digit == limit) ? 1 : 0;

            if (started == 0 && digit == 0) {
                ways += getCount(pos + 1, 10, 10, nextTight, 0);
            } else if (started == 0) {
                ways += getCount(pos + 1, 10, digit, nextTight, 1);
            } else {
                ways += getCount(pos + 1, prev1, digit, nextTight, 1);
            }
        }

        return dpCount[pos][prev2][prev1][tight][started] = ways;
    }

    private static long getWave(int pos, int prev2, int prev1,
                                int tight, int started) {

        if (pos == num.length()) {
            return 0;
        }

        if (dpWave[pos][prev2][prev1][tight][started] != -1) {
            return dpWave[pos][prev2][prev1][tight][started];
        }

        int limit = (tight == 1) ? num.charAt(pos) - '0' : 9;

        long ans = 0;

        for (int digit = 0; digit <= limit; digit++) {

            int nextTight = (tight == 1 && digit == limit) ? 1 : 0;

            if (started == 0 && digit == 0) {

                ans += getWave(pos + 1, 10, 10, nextTight, 0);

            } else if (started == 0) {

                ans += getWave(pos + 1, 10, digit, nextTight, 1);

            } else {

                long ways = getCount(
                        pos + 1,
                        prev1,
                        digit,
                        nextTight,
                        1
                );

                long futureWave = getWave(
                        pos + 1,
                        prev1,
                        digit,
                        nextTight,
                        1
                );

                long currentContribution = 0;

                if (prev2 != 10) {

                    boolean peak =
                            prev1 > prev2 &&
                            prev1 > digit;

                    boolean valley =
                            prev1 < prev2 &&
                            prev1 < digit;

                    if (peak || valley) {
                        currentContribution = ways;
                    }
                }

                ans += futureWave + currentContribution;
            }
        }

        return dpWave[pos][prev2][prev1][tight][started] = ans;
    }
}