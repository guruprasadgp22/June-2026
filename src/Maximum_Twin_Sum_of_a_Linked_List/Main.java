package Maximum_Twin_Sum_of_a_Linked_List;

import java.util.ArrayList;

class Node {
	int val;
	Node next;
	
	Node(int val) {
		this.val = val;
		this.next = null;
	}
}
public class Main {
	Node head;

	void addLast(int val) {
		Node newNode = new Node(val);
		if(head == null) {
			head = newNode;
			return;
		}
		Node curr = head;
		while(curr.next != null) {
			curr = curr.next;
		}
		curr.next = newNode;
		
	}
	
	public int pairSum(Node root) {
		ArrayList<Integer>  arr = new ArrayList<>();
		Node curr = root;
		while(curr != null) {
			arr.add(curr.val);
			curr = curr.next;
		}
		
		int left = 0;
		int right = arr.size()-1;
		
		int max = 0;
		
		while(left < right) {
			max = Math.max(max, arr.get(left++) + arr.get(right--));
		}
		
		return max;
	}
	public static void main(String[] args) {
		Main m = new Main();
		int[] arr = {1,2,3,9,5,6};
		
		for(int ele: arr) {
			m.addLast(ele);
		}
		System.out.println(m.pairSum(m.head));
		
	}
}
