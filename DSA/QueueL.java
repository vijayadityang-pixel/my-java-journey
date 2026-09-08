package DSA;

public class QueueL
{
    Node front;
    Node rear;

    // Node class
    class Node
    {
        int data;
        Node next;

        Node(int data)
        {
            this.data = data;
            this.next = null;
        }
    }

    public String toString()
    {
        if(front == null)
        {
            return "[]";
        }

        String res = "[";
        Node temp = front;

        while(temp.next != null)
        {
            res += temp.data + ", ";
            temp = temp.next;
        }

        res += temp.data + "]";

        return res;
    }

   
    public void offer(int data)
    {
        Node n = new Node(data);

        if(front == null)
        {
            front = rear = n;
        }
        else
        {
            rear.next = n;
            rear = n;
        }
    }

    public int poll()
    {
        if(front == null)
        {
            throw new IndexOutOfBoundsException();
        }

        int data = front.data;

        if(front == rear)
        {
            front = rear = null;
        }
        else
        {
            front = front.next;
        }

        return data;
    }

   
    public int size()
    {
        int size = 0;

        Node temp = front;

        while(temp != null)
        {
            size++;
            temp = temp.next;
        }

        return size;
    }
    public boolean contains(int data)
    {
        Node temp = front;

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

public int search(int data)
{
    if(front == null)
       return -1;

    int rank = 1;
    Node temp = front;

    while(temp != null)
    {
        if(temp.data == data)
            return rank;

        temp = temp.next;
        rank++;
    }

    return -1;
}
}