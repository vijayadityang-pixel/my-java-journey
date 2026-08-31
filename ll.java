import java.util.LinkedList;
public class ll 
{
    public static void main(String[] args)
    {
        LinkedList<String> list = new LinkedList<String>();
        list.add("Apple");
        list.add("Banana");
        list.add("Mango");
        System.out.println("After add: " + list);
        list.addFirst("Orange");
        System.out.println("After addFirst: " + list);
        list.addLast("Grapes");
        System.out.println("After addLast: " + list);
        list.remove("Banana");
        System.out.println("After remove: " + list);
        String value = list.get(1);
       System.out.println("Element at index 1: " + value);
    }
}

