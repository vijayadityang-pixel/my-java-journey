package DSA;

public class ExecuteQ 
{
	public static void main(String[] args) 
	{
		QueueL q=new QueueL();
		q.offer(10);
		q.offer(20);
		q.offer(30);
		q.offer(40);
		q.offer(50);
		q.offer(60);
		System.out.println(q);
		System.out.println(q.poll());
		System.out.println(q);
		System.out.println(q.poll());
		System.out.println(q);
		System.out.println(q.contains(40));
		System.out.println(q.search(40));
		System.out.println(q);
	}
}
