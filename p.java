import java.util.PriorityQueue;
public class p {
    public static void main(String[] args)
    {
        PriorityQueue<Integer> pq = new PriorityQueue<Integer>();

        pq.offer(89);
        pq.offer(45);
        pq.offer(21);
        pq.offer(5);
        pq.offer(19);
        pq.offer(74);
        pq.offer(38);

        System.out.println("Priority Queue: " + pq);

        System.out.println("Poll: " + pq.poll());
       /*  System.out.println("Poll: " + pq.poll());
        System.out.println("Poll: " + pq.poll());
        System.out.println("Poll: " + pq.poll());
        System.out.println("Poll: " + pq.poll());
        System.out.println("Poll: " + pq.poll());
        System.out.println("Poll: " + pq.poll());*/
    }
}

