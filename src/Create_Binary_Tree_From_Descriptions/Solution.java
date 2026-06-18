package Create_Binary_Tree_From_Descriptions;

import java.util.HashMap;
import java.util.HashSet;

class Node {
     int val;
     Node left;
     Node right;
     Node() {
    	 
     }
     
     Node(int val) { 
    	 this.val = val;
     }
     
     Node(int val, Node left, Node right) {
         this.val = val;
         this.left = left;
         this.right = right;
     }
}

public class Solution {
    public Node createBinaryTree(int[][] descriptions) {
        HashMap<Integer, Node> map = new HashMap<>();
        HashSet<Integer> val = new HashSet<>();
        
        
        for(int[] arr: descriptions) {
        	
        	int parent = arr[0];
        	int child = arr[1];
        	int isLeft = arr[2];
        	
        	if(!map.containsKey(parent)) {
        		map.put(parent, new Node(parent));
        	}
        	
        	if(!map.containsKey(child)) {
        		map.put(child, new Node(child));
        	}
        	
        	if(isLeft == 1) {
        		map.get(parent).left = map.get(child);
        	} else {
        		map.get(parent).right = map.get(child);
        	}
        	
        	val.add(child);
        }
        
        for(int[] v: descriptions) {
        	if(!val.contains(v[0])) {
        		return map.get(v[0]);
        	}
        }
        
        return null;
    }
}