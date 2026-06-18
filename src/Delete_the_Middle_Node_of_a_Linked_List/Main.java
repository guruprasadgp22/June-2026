package Delete_the_Middle_Node_of_a_Linked_List;

class Node {
	int v;
	Node next;
	
	Node(int v) {
		this.v = v;
		this.next = null;
	}
}

class LinkedList {
	Node head;
	
	void addNode(int val) {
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
	
	void print() {
		if(head == null) {
			return;
		}
		Node curr = head;
		while(curr.next != null) {
			System.out.print(curr.v + " - >");
			curr = curr.next;
		}
		System.out.println(curr.v);
	}
	
	public Node deleteMiddle(Node root) {
		int count = 0;
		Node curr = root;
		
		while(curr != null) {
			count++;
			curr = curr.next;
		}
		
		int mid = count/2;
		count = 0;
		if(mid == 0) {
			return null;
		}
		
		Node prev = root;
		curr = root;
		
		while(count < mid) {
			count++;
			prev = curr;
			curr = curr.next;
		}
		
		if(curr.next == null) {
			prev.next = null;
		} else {
			prev.next = curr.next;
		}
		
		return root;
	}
}

public class Main {
	public static void main(String[] args) {
		LinkedList m = new LinkedList();
		
		int[] arr = {1,2,3,4};
		for(int ele: arr) {
			m.addNode(ele);
		}
		
		m.print();
		
		m.head = m.deleteMiddle(m.head);
		m.print();
	}
}
