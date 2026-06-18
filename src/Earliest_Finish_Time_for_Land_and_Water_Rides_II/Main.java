package Earliest_Finish_Time_for_Land_and_Water_Rides_II;

public class Main {
	public static void main(String[] args) {
		int[] landStartTime = {2,8}; 
		int[] landDuration = {4,1};
		int[] waterStartTime = {6};
		int[] waterDuration = {3};
		
		System.out.println("Output: " + solution(landStartTime, landDuration, waterStartTime, waterDuration));
	}
	
	public static int solution(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
		int m = landDuration.length;
		int n = waterDuration.length;
		int land = Integer.MAX_VALUE;
        int water = Integer.MAX_VALUE;
        int landWater = Integer.MAX_VALUE;
        int waterLand = Integer.MAX_VALUE;

        for(int i=0;i<m;i++) {
            land = Math.min(landStartTime[i] + landDuration[i], land);
        }

        for(int i=0;i<n;i++) {
            water = Math.min(waterStartTime[i] + waterDuration[i], water);
            landWater = Math.min(landWater, Math.max(waterStartTime[i], land) + waterDuration[i]);
        }

        for(int i=0;i<m;i++) {
            waterLand = Math.min(waterLand, Math.max(landStartTime[i], water) + landDuration[i]);
        }

        return Math.min(waterLand, landWater);
	}
}
