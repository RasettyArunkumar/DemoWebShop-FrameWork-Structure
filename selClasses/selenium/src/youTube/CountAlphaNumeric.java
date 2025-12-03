package youTube;

public class CountAlphaNumeric {
public static void main(String[] args) {
	String str="Automation@123*".toLowerCase();
	int alphaCount=0,sCount=0,numCount=0;
	for(int i=0;i<str.length();i++) {
	char ch=	str.charAt(i);
	
	if(ch>='a' && ch<='z') {
		alphaCount++;
	}
	else if(ch>='0' && ch<='9') {
		numCount++;
	}else {
		sCount++;
	}
		Character.isLetterOrDigit(ch);
	}
	System.out.println("alphasCount: "+alphaCount);
	System.out.println("specialCount: "+sCount);
	System.out.println("numCount: "+numCount);
}
}
