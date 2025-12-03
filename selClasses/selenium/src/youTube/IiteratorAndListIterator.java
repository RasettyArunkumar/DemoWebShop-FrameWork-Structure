package youTube;

import java.util.ArrayList;
import java.util.ListIterator;

public class IiteratorAndListIterator {
public static void main(String[] args) {
	ArrayList<Integer> list=new ArrayList<Integer>();
	for(int i=1;i<=10;i++) {
		list.add(i);
	}
	System.out.println(list);
	
/*	Iterator itr=list.iterator();
	
	while(itr.hasNext()) {
		int num = (Integer) itr.next();
		if(num %2!=0) {
			itr.remove();
		}
	}
	System.out.println(list);*/
	
	
	ListIterator litr=list.listIterator();
	
	while(litr.hasNext()) {
	
		int n=(Integer)litr.next();
		if(n==2) {
			litr.set(10);
		}
		else if(n%2!=0) {
			litr.set(0);
		}
		
	}
	litr.add(100);
	
	
	System.out.println(list);
	
	
	System.out.println("reverse order");
	while(litr.hasPrevious()) {
		
		System.out.print(litr.previous()+" ");
	}
	
}
}
