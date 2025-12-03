package youTube;

public class ReverseSen {
public static void main(String[] args) {
	String str="this is a java program";
	String rev="";
	String[] words=str.split(" ");
	
	for(int i=words.length-1;i>=0;i--) {
		rev+=words[i]+" ";
	}
	System.out.println(rev);
}
}
