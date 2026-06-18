package Create_Binary_Tree_From_Descriptions;

public class Main {
	public static void main(String[] args) {
		int[][] descriptions = {
				{20,15,1},
				{20,17,0},
				{50,20,1},
				{50,80,0},
				{80,19,1}
		};
		
		Solution sol = new Solution();
		System.out.println(sol.createBinaryTree(descriptions).val);
	}
}
