public class Stringproblem
{
    public static void main(String[] args)
    {
        String s1= "Banglore";
        String s2= "Banglore";
        String s3 = new String("Hello");
        System.out.println(s1==s2);
        String s4= new String("Hello");
        System.out.println(s3==s4);
        String s5="Hello";
        String s6="hello";
        System.out.println(s5==s6);
        String s7 = "Hi";
        String s8 = "Hi";
        System.out.println(s7==s8);
    }
}
