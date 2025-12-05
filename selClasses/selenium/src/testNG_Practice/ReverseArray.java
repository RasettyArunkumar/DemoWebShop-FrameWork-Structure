package testNG_Practice;

import java.util.Arrays;

public class ReverseArray {
public static void main(String[] args) {
	int[] actual= {1,2,3,4,5};
	int[] reverse=new int[actual.length];
	int j=actual.length-1;
	System.out.println("Actual: "+Arrays.toString(actual));
	for(int i=0;i<reverse.length;i++) {
		reverse[i]=actual[j];
		j--;
	}
	System.out.println("Reversed: "+Arrays.toString(reverse));
}
}
