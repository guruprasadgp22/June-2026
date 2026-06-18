package Partition_Array_According_to_Given_Pivot;

import java.util.ArrayList;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		int[] arr = {9,12,5,10,14,3,10};
		int pivot = 10;
		
		Main m = new Main();
		arr = m.pivotArr(arr, pivot);
		
		for(int ele: arr) {
			System.out.print(ele + " ");
		}
	}
	public int[] pivotArr(int[] nums, int pivot) {
		int i = 0;
		int i2 = 0;
		int j = nums.length-1;
		int j2 = nums.length-1;
		int n = nums.length;
		while(i < n) {
			if(nums[i] < pivot) {
				nums[i2] = nums[i];
				i2++;
			}
			if(nums[j] > pivot) {
				nums[j2] = nums[j];
				j2--;
			}
			i++;
			j--;
		}
		
		while(i2 <= j2) {
			nums[i2] = pivot;
			nums[j2] = pivot;
			i2++;
			j2--;
		}
		
		return nums;
	}
	
	public int[] pivotArray(int[] nums, int pivot) {
		List<Integer> less = new ArrayList<>();
		List<Integer> greate = new ArrayList<>();
		List<Integer> pi = new ArrayList<>();
		
		for(int ele: nums) {
			if(ele < pivot) {
				less.add(ele);
			} else if(ele > pivot) {
				greate.add(ele);
			} else {
				pi.add(ele);
			}
		}
		
		int  i = 0;
		for(int ele: less) {
			nums[i++] = ele;
		}
		
		for(int ele: pi) {
			nums[i++] = ele;
		}
		
		for(int ele: greate) {
			nums[i++] = ele;
		}
		
		return nums;
	}
	
	
}
