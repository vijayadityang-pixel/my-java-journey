package DSA;

import java.util.*;

public class GraphTraversal 
{
    public List<Integer> bfs(ArrayList<ArrayList<Integer>> adj) 
    {
        int V = adj.size();

        boolean[] vis = new boolean[V];
        java.util.Queue<Integer> q = new java.util.LinkedList<Integer>();
        List<Integer> result = new ArrayList<>();

        if (V == 0)
            return result;

        // Start BFS from vertex 0
        q.offer(0);
        vis[0] = true;

        while (!q.isEmpty()) 
        {
            int current = q.poll();
            result.add(current);

            // Visit all unvisited neighbors
            for (Integer neighbor : adj.get(current)) 
            {
                if (!vis[neighbor]) 
                {
                    q.offer(neighbor);
                    vis[neighbor] = true;
                }
            }
        }

        return result;
    }

    public static void main(String[] args) 
    {
        GraphTraversal g = new GraphTraversal();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        // Create 5 vertices
        for (int i = 0; i < 5; i++)
        {
            adj.add(new ArrayList<>());
        }

        // Add edges
        adj.get(0).add(1);
        adj.get(0).add(2);

        adj.get(1).add(0);
        adj.get(1).add(3);
        
     

        adj.get(2).add(0);
        adj.get(2).add(4);

        adj.get(3).add(1);
        adj.get(4).add(2);

        System.out.println(g.bfs(adj));
    }
}