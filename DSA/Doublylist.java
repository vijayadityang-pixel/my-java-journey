package DSA;

public class Doublylist
{
    DNode head;
    DNode tail;

    public void add(int data)
    {
        DNode n = new DNode(data);

        if(head == null)
        {
            head = tail = n;
            return;
        }

        n.prev = tail;
        tail.next = n;
        tail = n;
    }

    public String toString()
    {
        if(head == null)
        {
            return "[]";
        }

        String res = "[";
        DNode temp = head;

        while(temp.next != null)
        {
            res += temp.data + ", ";
            temp = temp.next;
        }

        res += temp.data + "]";

        return res;
    }

    public String reverseT()
    {
        if(head == null)
        {
            return "[]";
        }

        String res = "[";
        DNode temp = tail;

        while(temp.prev != null)
        {
            res += temp.data + ", ";
            temp = temp.prev;
        }

        res += temp.data + "]";

        return res;
    }

    public void addFirst(int data)
    {
        DNode n = new DNode(data);

        if(head == null)
        {
            head = tail = n;
            return;
        }

        n.next = head;
        head.prev = n;
        head = n;
    }

    public void removeLast()
    {
        if(head == null)
        {
            return;
        }

        if(head == tail)
        {
            head = tail = null;
            return;
        }

        DNode end = tail.prev;

        end.next = null;
        tail.prev = null;
        tail = end;
    }

    public int size()
    {
        int size = 0;
        DNode temp = head;

        while(temp != null)
        {
            size++;
            temp = temp.next;
        }

        return size;
    }

    public void addM(int data, int index)
    {
        if(index < 0 || index > size())
        {
            return;
        }

        if(index == 0)
        {
            addFirst(data);
            return;
        }

        if(index == size())
        {
            DNode n = new DNode(data);

            n.prev = tail;
            tail.next = n;
            tail = n;

            return;
        }

        DNode n = new DNode(data);
        DNode temp = head;

        for(int count = 0; count < index - 1; count++)
        {
            temp = temp.next;
        }

        n.prev = temp;
        n.next = temp.next;

        temp.next.prev = n;
        temp.next = n;
    }

    public void removeFirst()
    {
        if(head == null)
        {
            return;
        }

        if(head == tail)
        {
            head = tail = null;
            return;
        }

        DNode temp = head;

        head = head.next;
        head.prev = null;
        temp.next = null;
    }

    public void removeM(int index)
    {
        if(index < 0 || index >= size())
        {
            return;
        }

        if(index == 0)
        {
            removeFirst();
            return;
        }

        if(index == size() - 1)
        {
            removeLast();
            return;
        }

        DNode temp = head;

        for(int count = 0; count < index; count++)
        {
            temp = temp.next;
        }

        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;

        temp.prev = null;
        temp.next = null;
    }

    public boolean contains(int data)
    {
        DNode temp = head;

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
        if(index < 0 || index >= size())
        {
            throw new IndexOutOfBoundsException();
        }

        DNode temp = head;

        int count = 0;

        while(count < index)
        {
            temp = temp.next;
            count++;
        }

        return temp.data;
    }

    public boolean isEmpty()
    {
        return head == null;
    }

    public void clear()
    {
        head = tail = null;
    }


    // ==============================
    // CIRCULAR DOUBLY LIST METHODS
    // ==============================

    public String circularToString()
    {
        if(head == null)
        {
            return "[]";
        }

        String res = "[";
        DNode temp = head;

        do
        {
            res += temp.data;
            temp = temp.next;

            if(temp != head)
            {
                res += ", ";
            }

        } while(temp != head);

        res += "]";

        return res;
    }

    public void circularaddFirst(int data)
    {
        DNode n = new DNode(data);

        if(head == null)
        {
            head = tail = n;

            n.next = head;
            n.prev = tail;

            return;
        }

        n.next = head;
        n.prev = tail;

        head.prev = n;
        tail.next = n;

        head = n;
    }

    public void circularaddLast(int data)
    {
        DNode n = new DNode(data);

        if(head == null)
        {
            head = tail = n;

            n.next = head;
            n.prev = tail;

            return;
        }

        n.prev = tail;
        n.next = head;

        tail.next = n;
        head.prev = n;

        tail = n;
    }

    public void circularremoveFirst()
    {
        if(head == null)
        {
            return;
        }

        if(head == tail)
        {
            head = tail = null;
            return;
        }

        DNode temp = head;

        head = head.next;

        head.prev = tail;
        tail.next = head;

        temp.next = null;
        temp.prev = null;
    }

    public void circularremoveLast()
    {
        if(head == null)
        {
            return;
        }

        if(head == tail)
        {
            head = tail = null;
            return;
        }

        DNode temp = tail;

        tail = tail.prev;

        tail.next = head;
        head.prev = tail;

        temp.next = null;
        temp.prev = null;
    }
    public void rotateR(int k)
    {
        if(head == null || head == tail)
        {
            return;
        }

        int size = 1;
        DNode temp = head;

        while(temp.next != head)
        {
            size++;
            temp = temp.next;
        }

        k = k % size;

        for(int i = 0; i < k; i++)
        {
            head = head.prev;
            tail = tail.prev;
        }
    }
    public void rotateL(int k)
    {
        if(head == null || head == tail)
        {
            return;
        }

        int size = 1;
        DNode temp = head;

        while(temp.next != head)
        {
            size++;
            temp = temp.next;
        }

        k = k % size;

        for(int i = 0; i < k; i++)
        {
            head = head.next;
            tail = tail.next;
        }
    }

    // ==============================
    // MAIN METHOD
    // ==============================

    public static void main(String[] args)
    {
        Doublylist dl = new Doublylist();

        System.out.println("before adding");
        System.out.println(dl);

        dl.add(10);
        dl.add(20);
        dl.add(30);
        dl.add(40);
        dl.add(50);

        System.out.println("after adding");
        System.out.println(dl);

        dl.addFirst(100);

        System.out.println("after add at first");
        System.out.println(dl);

        System.out.println("reverse");
        System.out.println(dl.reverseT());

        dl.removeLast();

        System.out.println("after remove from last");
        System.out.println(dl);

        dl.removeFirst();

        System.out.println("after remove from First");
        System.out.println(dl);

        dl.addM(25, 3);

        System.out.println("after adding");
        System.out.println(dl);

        dl.removeM(2);

        System.out.println("after removal");
        System.out.println(dl);

        System.out.println("reverse");
        System.out.println(dl.reverseT());

        System.out.println("contains: " + dl.contains(25));

        System.out.println(dl.isEmpty());

        System.out.println(dl.get(2));


        // ==============================
        // CIRCULAR LIST
        // ==============================

        Doublylist cl = new Doublylist();

        cl.circularaddLast(10);
        cl.circularaddLast(20);
        cl.circularaddLast(30);
        cl.circularaddLast(40);
        cl.circularaddLast(50);
        cl.circularaddFirst(25);
        System.out.println(cl.circularToString());

        cl.circularaddLast(35);
        System.out.println(cl.circularToString());

        cl.circularremoveFirst();
        System.out.println(cl.circularToString());

        cl.circularremoveLast();
        System.out.println(cl.circularToString());
        cl.rotateR(2);

        System.out.println(cl.circularToString());
        cl.rotateL(2);

        System.out.println(cl.circularToString());
        
    }
}