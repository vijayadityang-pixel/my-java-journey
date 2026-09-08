package DSA;

import java.util.EmptyStackException;

public class StackL 
{
	Node top;
	//push//
	public void push(int data)
	{
		Node n =new Node(data);
		n.next=top;
		top=n;
	}
	 public int size()
	    {
	        int size = 0;

	        Node temp = top;

	        while(temp != null)
	        {
	            size++;
	            temp = temp.next;
	        }

	        return size;
	    }
	//pop//
	public int pop()
	{ 
		if(top==null)
		{
			throw new EmptyStackException();
		}
		
			Node temp=top;
			top=top.next;
			temp.next=null;
		
		return temp.data;
	}
	public int peek()
	{ 
		if(top==null)
		{
			throw new EmptyStackException();
		}
		
		return top.data;
	}
	
	//Search//
	public int search(int data)
	{
	    if(top == null)
	       return -1;

	    int rank = 1;
	    Node temp = top;

	    while(temp != null)
	    {
	        if(temp.data == data)
	            return rank;

	        temp = temp.next;
	        rank++;
	    }

	    return -1;
	}
	public boolean isEmpty()
	{
		if(top==null)
			return true;
		else
			return false;
	}
	public String toString()
	{
	    if(top == null)
	        return "[]";

	    String res = "[";
	    Node temp = top;

	    while(temp != null)
	    {
	        res += temp.data;

	        if(temp.next != null)
	            res += ", ";

	        temp = temp.next;
	    }

	    res += "]";

	    return res;
	}
}