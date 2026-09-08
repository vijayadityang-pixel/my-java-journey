package DSA;
import java.util.*;
public class dis 
{
	 public List<Integer> dfs(ArrayList<ArrayList<Integer>> adj)
	    {
	        int V = adj.size();

	        boolean[] vis = new boolean[V];
	        List<Integer> result = new ArrayList<>();

	        // Visit every component
	        for (int i = 0; i < V; i++)
	        {
	            if (!vis[i])
	            {
	                dfsRecursive(i, adj, vis, result);
	            }
	        }

	        return result;
	    }

	    public void dfsRecursive(int current,
	                             ArrayList<ArrayList<Integer>> adj,
	                             boolean[] vis,
	                             List<Integer> result)
	    {
	        vis[current] = true;
	        result.add(current);

	        for (Integer neighbor : adj.get(current))
	        {
	            if (!vis[neighbor])
	            {
	                dfsRecursive(neighbor, adj, vis, result);
	            }
	        }
	    }

	    public static void main(String[] args)
	    {
	        dis g = new dis();

	        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

	        for (int i = 0; i < 6; i++)
	        {
	            adj.add(new ArrayList<>());
	        }

	        // Component 1
	        adj.get(0).add(1);
	        adj.get(1).add(0);

	        adj.get(1).add(2);
	        adj.get(2).add(1);

	        // Component 2
	        adj.get(3).add(4);
	        adj.get(4).add(3);

	        // Vertex 5 is completely disconnected

	        System.out.println(g.dfs(adj));
	    }

}
