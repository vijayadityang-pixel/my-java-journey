package DSA;

import java.util.*;

public class GraphTraversalD
{
    public List<Integer> dfs(ArrayList<ArrayList<Integer>> adj)
    {
        int V = adj.size();

        boolean[] vis = new boolean[V];
        List<Integer> result = new ArrayList<>();

        if (V == 0)
            return result;

        dfsRecursive(0, adj, vis, result);

        return result;
    }

    public void dfsRecursive(int current,
                             ArrayList<ArrayList<Integer>> adj,
                             boolean[] vis,
                             List<Integer> result)
    {
        // Mark current vertex as visited
        vis[current] = true;

        // Add current vertex to result
        result.add(current);

        // Visit all unvisited neighbours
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
        GraphTraversalD g = new GraphTraversalD();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < 5; i++)
        {
            adj.add(new ArrayList<>());
        }

        adj.get(0).add(1);
        adj.get(0).add(2);

        adj.get(1).add(3);

        adj.get(2).add(4);

        System.out.println(g.dfs(adj));
    }
}