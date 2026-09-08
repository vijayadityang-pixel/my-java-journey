package DSA;

public class ExecuteH 
{
	public static void main(String[] args)
	{
		Hashset h = new Hashset(10);
		h.add(18);
		h.add(72);
		h.add(54);
		h.add(11);
		h.add(89);
		h.add(66);
		h.add(41);
		h.add(45);
		h.add(99);
		h.add(5);
		h.add(72);
		h.add(60);
		h.add(74);
		h.add(54);
		h.add(68);
		h.add(88);
		System.out.println(h);
		h.remove(99);
		h.remove(66);
		System.out.println(h);
		System.out.println(h.contains(89));
		System.out.println(h.contains(69));
		
	}
}
