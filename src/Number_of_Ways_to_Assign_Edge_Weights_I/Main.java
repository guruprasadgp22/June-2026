package Number_of_Ways_to_Assign_Edge_Weights_I;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
	final long mod = 1_000_000_007;
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[][] arr = new int[sc.nextInt()][2];
		
		for(int i=0;i<arr.length;i++) {
			arr[i][0] = sc.nextInt();
			arr[i][1] = sc.nextInt();
		}
		
		Main m = new Main();
		System.out.println(m.assignEdgeWeights(arr));
		sc.close();
	}
	
	public int assignEdgeWeights(int[][] edges) {
        int n = edges.length+1;
        
        List<Integer>[] graph = new ArrayList[n+1];
        for(int i=1;i<=n;i++) {
        	graph[i] = new ArrayList<>();
        }
        
        for(int[] e: edges) {
        	int u = e[0];
        	int v = e[1];
        	graph[u].add(v);
        	graph[v].add(u);
        }
        
        int maxDepth = DFS(1, -1, graph);
        
        return power(2, maxDepth-1);
        
    }

	private int DFS(int source, int parent, List<Integer>[] graph) {
		int maxDepth = 0;
		
		for(int next: graph[source]) {
			if(next != parent) {
				maxDepth = Math.max(maxDepth, 1 + DFS(next, source, graph));
			}
		}
		
		return maxDepth;
	}

	private int power(int base, int exp) {
		long ans = 1;
		long bas = base % mod;
		
		while(exp > 0) {
			if((exp & 1) == 1) {
				ans = (ans * bas) % mod;
			}
			bas = (bas*bas) % mod;
			exp = exp >> 1;
		}
		
		return (int) ans;
	}
}
