import java.util.ArrayList;

public class Collections 
{
    public static void main(String[] args) 
    {
        ArrayList<Integer> al = new ArrayList();
        //Adding
        al.add(10);
        al.add(56);
        al.add(89);
        al.add(12);
        al.add(108);
        al.add(75);
        System.out.println("A1: " +al);
        Integer i=10;
        al.remove(i);
        System.out.println("A1: " +al);
    

    }
}
