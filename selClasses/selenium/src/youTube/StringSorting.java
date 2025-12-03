package youTube;

import java.util.Arrays;
import java.util.Comparator;

public class StringSorting implements Comparator {
public static void main(String[] args) {
	String str1="listen";
	String str2="silent";
	
	char[] ch1=str1.toCharArray();
	char[] ch2=str2.toCharArray();
	
	
	String[] s1= {"q","a","e","z","f"};
	
	System.out.println("Original : "+Arrays.toString(s1));
	Arrays.sort(s1, new StringSorting());
	System.out.println("Descending: "+Arrays.toString(s1));
	if(Arrays.equals(ch1, ch2)) {
		System.out.println("anagram");
	}else {
		System.out.println("not anagram");
	}

}

public int compare(Object o1,Object o2) {
	String c1=o1.toString();
	String c2=o2.toString();
	
	return -c1.compareTo(c2);
}
}
