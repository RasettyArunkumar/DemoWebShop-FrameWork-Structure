package youTube;

import java.util.Arrays;

public class ArrayInNewVar {
public static void main(String[] args) {
	int [] arr1= {1,5,3,9,0,2};
	int [] arr2=new int[arr1.length];
	
	int j=arr1.length-1;
	
	for(int i=0;i<arr2.length;i++) {
		
		arr2[i]=arr1[j];
		j--;
	}
	System.out.println(Arrays.toString(arr2));
}
}
