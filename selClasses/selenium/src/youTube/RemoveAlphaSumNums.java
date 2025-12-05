package youTube;

public class RemoveAlphaSumNums {
public static void main(String[] args) {
String str="Aru@#$123__97m3j";
str=str.replaceAll("[^0-9]", "");
Integer num=Integer.parseInt(str);
System.out.println(str);
int sum=0;
while(num>0) {
	int d=num%10;
	sum+=d;
	num/=10;
}
System.out.println(sum);
}
}
