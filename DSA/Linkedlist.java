package DSA;

public class Linkedlist 
{
	Node head;
	Node tail;
	public String toString()
	{
	    if(head == null)
	    {
	        return "[]";
	    }

	    String res = "[";
	    Node temp = head;

	    while(temp.next != null)
	    {
	        res += temp.data + ", ";
	        temp = temp.next;
	    }

	    res += temp.data + "]";

	    return res;
	}
	public void add(int data)
	{
		Node n= new Node(data);
		if(head==null)
		{
			head=tail=n;
		}
		else {
		tail.next=n;
		tail=tail.next;
	}
}
	public void addFirst(int data)
	{
		Node n=new Node(data);
		if(head==null)
		{
			head=tail=n;
		}
		else {
		
		n.next=head;
		head=n;
	}		
	}
	public void removeFirst()
	{
    		Node temp=head;
		head=head.next;
		temp.next=null;		
	}
    public void removeLast()
	{
    	if(head==null)
		{
			return;
		}
    	if(head==tail)
    	{
    		head=tail=null;
    		return;
    	}
    		Node end=head;
    		while(end.next.next!=null)
    		{
    			end=end.next;
    		}
    			end.next=null;
    			tail=end;		
	 }
    public int size()
    {
        int size = 0;

        Node temp = head;

        while(temp != null)
        {
            size++;
            temp = temp.next;
        }

        return size;
    }

    public void addM(int data, int index)
    {
      	Node n = new Node(data);
        if(index < 0 || index > size())
        {
            return;
        }

        if(index == 0)
        {
            addFirst(data);
            return;
        }
        if(index==size())
        {
        	   tail.next=n;
        	   tail=n;
        	   return;
        }
        Node temp = head;

        for(int count = 0; count < index - 1; count++)
        {
            temp = temp.next;
        }
        

        n.next = temp.next;
        temp.next = n;
    }
    public void remove(int index)
    {
    		if(index==0)
    		{
    			removeFirst();//Node n=new Node(); Node temp=head; head=head.next; temp.next=null;
    			return;
    		}
    		if(index<0||index>size())
    		{
    			return;
    		}
    		if(index==size()-1)
    		{
    			return;
    		}
    		Node temp=head;
    		for(int count=0;count<index-1;count++)
    		{
    			temp=temp.next;
    		}
    		Node x=temp.next;
    		temp.next=temp.next.next;
    		x.next=null;
    		
    }
    public boolean contains(int data)
    {
        Node temp = head;

        while(temp != null)
        {
            if(temp.data == data)
            {
                return true;
            }

            temp = temp.next;
        }

        return false;
    }
    public int get(int index)
    {
    		if(index<0||index>=size())
    			throw new  IndexOutOfBoundsException();
    		Node temp=head;
    		int count=0;
    		while(count<index)
    		{
    			temp=temp.next;
    			count++;
    		}
    		return temp.data;
    }
    public boolean isEmpty()
    {
    	if(head==null)
    	{
    		return true;
    	}
    	else
    	{
    		return false;
    	}
    	
    }
    public void clear() 
    {
    		head=tail=null;
    		
    }
    public void removeM(int data)
    {
    		Node temp=head;
    		if(head.data==data)
    		{
    			removeFirst();
    			return;
    		}
    		
    		while(temp.next!=null) {
    		if(temp.next.data==data)
    		{
    		   Node x=temp.next;
    		   temp.next=temp.next.next;
    		   x.next=null;
    		   if(temp.next==null)
    			   tail=temp;
    		   return;
    		}	
    		temp=temp.next;
    		}
    		return;
    }
    public void reverse()
    {
    	if(head!=null)
    	{
    		Node temp=head.next;
    		head.next=null;
    		while(temp!=null)
    		{
    			Node l=temp.next;
    			temp.next=head;
    			head=temp;
    			temp=l;
    		}
    		temp=head;
    		while(temp.next!=null)
    		{
    			temp=temp.next;
    			tail=temp;
    		}
    	}
    }
public static void main(String[] args)
{
    Linkedlist l = new Linkedlist();

    l.add(10);
    l.add(20);
    l.add(30);
    l.add(10);
    l.add(20);
    l.add(60);
    l.add(20);//tail
    l.add(80);
    //null
  /*  //System.out.println("After add: " + l);

    l.addFirst(5);

    System.out.println("After addFirst: " + l);
    l.removeFirst();
    System.out.println("After removeFirst"+l);
    //l.removeLast();
    //System.out.println("After removeLast"+l);
    System.out.println("size: "+l.size());
    l.addM(45, 5);
    System.out.println("After add: " + l);
    l.remove(4);
    System.out.println("remove: " + l);
    System.out.println("contains: " +l.contains(70) );
    System.out.println("number: " +l.get(2) );
    System.out.println("number: " +l.isEmpty() );
    //l.clear();
    //System.out.println("number: " +l.isEmpty() );*/
    l.removeM(80);
    System.out.println(l.tail.data);
    System.out.println("After removeM"+l);
    l.reverse();
    System.out.println(l.tail.data);
    System.out.println("After reverse"+l);
    
}
}


