package collections;

import java.util.ArrayList;

public class ArrayLists {
	public static void main(String[] args) {
		    ArrayList<Integer> list=new ArrayList<>();
		    list.add(3);
		    list.add(4);
		    list.add(7);
		    list.add(9);
		    
		    list.add(2, 12);
		    list.remove(2);

		    System.out.println(list);
		    for(int i:list) {
		    	System.out.println(i);
		    }
		    
		    
  
		
	}
}
