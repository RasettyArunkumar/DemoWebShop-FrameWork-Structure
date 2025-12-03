package youTube;

public class SuperDriver extends SuperCallStatement {
int age=23;
String name="Arun";
public SuperDriver(String name,int age) {
	super(name);
	
	this.age=age;
}
void name() {
	System.out.println("parent name: "+super.pname);
	System.out.println("Child name: "+this.name);
}

public static void main(String[] args) {
	SuperDriver dri=new SuperDriver("kumar",21);
	System.out.println(dri);
	dri.name();
}
public String toString() {
	return "name:"+this.name+"\n"+"Age: "+this.age;
}
}
