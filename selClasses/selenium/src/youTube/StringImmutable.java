package youTube;

public class StringImmutable {
public static void main(String[] args) {
	String str="hello";
	str.concat("world");
	System.out.println("it is from string: "+str);
	
	StringBuffer sb=new StringBuffer("hello");
	sb.append(" world");
	System.out.println("it is from stringbuffer: "+sb);
}
}
