package DSA;

public class Execute 
{
	public static void main (String[] args)
	{
		StackA s= new StackA(7);
		System.out.println(s);
		s.push(70);
		s.push(80);
		s.push(90);
		s.push(100);
		s.push(60);
		s.push(50);
		s.push(40);
		s.push(30);
		System.out.println(s);
		System.out.println(s.pop());
		System.out.println(s);
		System.out.println(s.pop());
		System.out.println(s.pop());
		System.out.println(s.peek());
		System.out.println(s);
		System.out.println(s.search(80));
	}
}
