package DSA;

import java.util.EmptyStackException;

public class Queue 
{
	int [] queue;
	int front;
	int rear;
	
	Queue(int size)
	{
		queue = new int[size];
		front=0;
		rear=-1;
	}
	public int size() 
	{
		return queue.length;
	}
	public void offer(int data)
	{
		if(rear ==size()-1)
		{
			System.out.println("Queue Overflow");
			return;
		}
		queue[++rear]=data;
	}
	public int poll()
	{
		if(front>rear)
		{
			throw new IndexOutOfBoundsException("Queue Underflow");
		}
		else
		{
			return queue[front++];
		}
	}
	public int peek()
	{
		if(front>rear)
		{
			throw new IndexOutOfBoundsException("Queue Underflow");
		}
		else
		{
			return queue[front];
		}
	}
	public int rear()
	{
		if(rear==-1)
		{
			throw new IndexOutOfBoundsException("Queue Underflow");
		}
		else
		{
			return queue[rear];
		}
	}
	public boolean isEmpty()
	{
		if(front>rear)
			return true;
		else
			return false;
	}
	public String toString()
	{
		if(front>rear)
		{
			return "[]";
		}
		String res="[";
		for(int i=front;i<rear;i++)
		{
			res+=queue[i]+", ";
		}
		res+=queue[rear]+"]";
		return res;
	}
}
