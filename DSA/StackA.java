package DSA;

import java.util.EmptyStackException;

public class StackA 
{
	int [] stack;
	int top;
	StackA(int size)
	{
		stack = new int[size];
		top=-1;
	}
	public int size()
	{
		return stack.length;
		
	}
	public void push(int data)
	{
		if(top==size()-1)
		{
			System.out.println("Stack overflow");
			return;
		}
		else
		{
			stack[++top]=data;
		}
	}
	public int pop()
	{
		
		if(top==-1)
		{
			throw new EmptyStackException();
			
			
		}
		else
		{
			
			return stack[top--];
			
			
		}
		
	}
	public int peek()
	{
		if(top==-1)
		{
			throw new EmptyStackException();	
		}
		else
		{
			return stack[top];
			
		}
		
	}
	public int search(int data)
	{
		if(top==-1)
		{
			return -1;
		}
		else
		{
			int rank=1;
			boolean found=false;
			for(int i=top;i>=0;i--)
			{
				if(stack[i]==data) {
				    found=true;
				     break;}
				else 
				{
					rank++;
			    }
			}
				if (found)
				{
					return rank;
				}
				else 
				{
					return -1;
				}
			}
		
	     }
	
	public String toString()
	{
		if(top==-1)
		{
			return "[]";
		}
		else
		{
			String res="[";
			for(int i=0;i<top;i++)
			{
				res+=stack[i]+", ";
				
			}
			res+=stack[top]+"]";
			return res;
		}
		
	
	}
	
}
