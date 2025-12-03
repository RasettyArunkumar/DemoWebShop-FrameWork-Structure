package youTube;

import java.util.Arrays;

public class Stringsorting2 {
	public static void main(String[] args) {
		String str = "hello";
		char[] ch = str.toCharArray();
		for (int i = 0; i < str.length(); i++) {
			for (int j = i + 1; j < str.length(); j++)
				if(ch[i]>ch[j]) {
					char temp=ch[i];
					ch[i]=ch[j];
					ch[j]=temp;
				}
		}
		
	System.out.println(Arrays.toString(ch));
	
	String s=new String(ch);
	System.out.println(s);
	}
}
