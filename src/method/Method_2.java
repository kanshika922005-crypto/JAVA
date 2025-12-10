package method;

public class Method_2 {
	String name2()
	{
		String fname="Kanshika";
		String lnname="Karnan";
		return fname+lnname;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Method_2 j=new Method_2();
String f=j.name2();
System.out.println("with return type no parameter");
System.out.println(f);
System.out.println(j.name2());
	}

}
