package DSA;

	//import java.util.HashMap;
	public class executeHM 
	{
	public static void main(String[] args) {
		{
			Hmap h = new Hmap(10);
			h.add(18,"Vijay");
			h.add(72,"G1");
			h.add(54,"Nawaz");
			h.add(11,"Kishan");
			h.add(89,"Nishanth");
			h.add(66,"Mohan");
			h.add(41,"Abhishek");
			h.add(45,"Nitin");
			h.add(18,"Aditya");
			
			System.out.println(h);
			h.remove(99);
			//h.remove(66);
			System.out.println(h);
			System.out.println(h.contains(18));
			System.out.println(h.contains(72));
			System.out.println(h.search(18));
			System.out.println(h.search("Mohan"));
		}
	}
	}
//		int [] arr= {42,88,19,17,19,34,45,19,19};
//	
//		HashMap<Integer,Integer> hg=new HashMap<>();
//		for(int i=0;i<arr.length;i++)
//		{
//			int k=arr[i];
//		
//		    if(hg.containsKey(k))
//			{
//				int v=hg.get(k);
//				hg.put(k,v+1);
//			}
//			else
//			{
//				hg.put(k,1);
//			}
//		}
//		System.out.println(hg);
//	}
//	}
	
	

	
	

