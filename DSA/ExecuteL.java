package DSA;

public class ExecuteL 
{
	public static void main (String[] args)
	{
		StackL s= new StackL();
		String str = "lee*t*coo*de";
		String res="";
		for(int i = 0; i < str.length(); i++)
		{
		    if(str.charAt(i) != '*')
		    {
		        s.push(str.charAt(i));
		    }
		    else
		    {
		            s.pop();
		    }
		}
			System.out.println(s);
			int t=s.size();
			for(int i=0;i<t;i++)
			{
				char c=(char)s.pop();
				res=c+res;
			}
			System.out.println(res);
		}
		
		/*
		 * System.out.println(s); s.push(70); s.push(80); s.push(90); s.push(100);
		 * s.push(60); s.push(50); s.push(40); s.push(30); System.out.println(s);
		 * System.out.println("Popped: "+s.pop());
		 * System.out.println("After pop top is: "+s.peek());
		 * System.out.println("The rank of number passed is  "+s.search(800));
		 */
}

