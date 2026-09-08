package DSA;

public class Hmap 
{
    MNode[] table;
    Hmap(int length)
    {
        table = new MNode[length];
    }
    public void add(int key, String value)
    {
        int index = key % table.length;
        if(table[index] == null)
        {
            table[index] = new MNode(key, value);
            return;
        }
        MNode temp = table[index];
        while(temp != null)
        {
            if(temp.key == key)
            {
                temp.value = value;
                return;
            }
            if(temp.next == null)
            {
                break;
            }
            temp = temp.next;
        }

        temp.next = new MNode(key, value);
    }

    public void remove(int key)
    {
        int index = key % table.length;
        MNode temp = table[index];
        if(temp == null)
        {
            return;
        }

        // If first node has the key
        if(temp.key == key)
        {
            table[index] = temp.next;
            return;
        }

        // Search remaining nodes
        while(temp.next != null)
        {
            if(temp.next.key == key)
            {
                temp.next = temp.next.next;
                return;
            }

            temp = temp.next;
        }
    }

    public boolean contains(int key)
    {
        int index = key % table.length;

        MNode temp = table[index];

        while(temp != null)
        {
            if(temp.key == key)
            {
                return true;
            }

            temp = temp.next;
        }

        return false;
    }
    public 	String search(int key)
    {
    	int index = key % table.length;

        MNode temp = table[index];
        while(temp!=null)
        {
        	if(temp.key==key)
        	{
        		return temp.value;
        	}
        
        	temp=temp.next;
        }
        return null;
    }
    public 	int search(String value)
    { 
   	for(int i = 0; i < table.length; i++)
        {
            MNode temp = table[i];

            while(temp != null)
            {
                if(temp.value.equals(value))
                {
                    return temp.key;
                }

                temp = temp.next;
            }
        }

        return -1;
    }

//    public String toString()
//    {
//        String res = "";
//
//        for(int i = 0; i < table.length; i++)
//        {
//            res += i + "--->";
//
//            MNode temp = table[i];
//
//            while(temp != null)
//            {
//                res += "(" + temp.key + ", " + temp.value + ")--->";
//                temp = temp.next;
//            }
//
//            res += "null\n";
//        }
//
//        return res;
//    }
//}
    public String toString()
    {
    	String res="[";
    	for(int i=0;i<table.length;i++)
    	{
    		MNode temp=table[i];
    		while(temp!=null&&temp.next!=null)
    		{
    			res+="("+temp.key+", "+temp.value+")"+", ";
    			temp=temp.next;
    		}
    		if(temp!=null&&i==table.length-1)
    			res+="("+temp.key+", "+temp.value+")";
    		else if(temp!=null)
    		{
    			res+="("+temp.key+", "+temp.value+")"+", ";
    		}
    		
    	}
    	return res+="]";
    }
    }
    
    