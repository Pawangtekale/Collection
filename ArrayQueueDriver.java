package Collection;

public class ArrayQueueDriver extends ArrayQueue{

	public static void main(String[] args)
	{
		ArrayQueue<Integer> aq = new ArrayQueue<Integer>();
		
		aq.add(10);
		aq.add(20);
		aq.add(30);
		aq.add(40);
		aq.add(50);
		aq.add(60);
		aq.add(70);
		
		System.out.println(aq);
		aq.remove();
		aq.remove();
		
		System.out.println(aq);
		
	}
	
	
}