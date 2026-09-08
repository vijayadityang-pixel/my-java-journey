package DSA;

public class Hashset 
{
	Node [] table;
	
	Hashset(int length)
	{
		table = new Node[length];
	}
	public void add(int data)
	{
		int index=data%table.length;
		if(table[index]==null)
		{
			table[index]=new Node(data);
			return;
		}
		Node temp=table[index];
		while(temp!=null)
		{
			if(temp.data==data)
			{
				return;
			}
			if(temp.next==null)
			{
				break;
			}
			temp=temp.next;
		}
		temp.next=new Node(data);
	}
	public void remove(int data)
	{
		int index=data%table.length;
		Node temp=table[index];
		if(temp==null)
		{
			return;
		}
		if(temp.data==data) {
			table[index]=temp.next;
		}
		while(temp.next!=null)
		{
			if(temp.next.data==data)
			{
				temp.next=temp.next.next;
				return;
			}
			temp=temp.next;
		}
	}
	public boolean contains(int  data)
	{
		int index=data%table.length;
		Node temp=table[index];
		if(temp==null)
		{
			return false;
		}
		
		while(temp!=null)
		{
			if(temp.data==data)
			{
				
				return true;
			}
			temp=temp.next;
		}
		return false;
	}
	
/*
 * public String toString() { String res=""; for(int i=0;i<table.length;i++) {
 * res+=i+"--->"; Node temp=table[i]; while(temp!=null && temp.next!=null) {
 * res+=temp.data+"--->"; temp=temp.next; } if(temp!=null && temp.next==null) {
 * res+=temp.data+"--->null\n"; } if(temp==null) { res+="null\n"; } } return
 * res; } }
 */
public String toString()
{
	String res="[";
	for(int i=0;i<table.length;i++)
	{
		Node temp=table[i];
		while(temp!=null&&temp.next!=null)
		{
			res+=temp.data+", ";
			temp=temp.next;
		}
		if(temp!=null&&i==table.length-1)
			res+=temp.data;
		else if(temp!=null)
		{
			res+=temp.data+", ";
		}
		
	}
	return res+="]";
}
}