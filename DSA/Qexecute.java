package DSA;

public class Qexecute 
{
	public static void main (String[] args)
	{
		Queue q= new Queue(7);
		System.out.println(q);
		q.offer(10);
		q.offer(20);
		q.offer(30);
		q.offer(40);
		q.offer(50);
		System.out.println(q);
		System.out.println(q.poll());
		System.out.println(q.poll());
		System.out.println(q.rear());
		System.out.println(q.isEmpty());
	}
}
