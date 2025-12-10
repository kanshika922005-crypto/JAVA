package Operator;

public class Operator_full {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a=10,b=5;
System.out.println("Arithmetic Operators:");
System.out.println("a+b="+(a+b));
System.out.println("a-b="+(a-b));
System.out.println("a*b="+(a*b));
System.out.println("a/b="+(a/b));
System.out.println("a%b="+(a%b));

System.out.println("\n Relational operators:");
System.out.println("a==b:"+(a==b));
System.out.println("a!=b:"+(a!=b));
System.out.println("a>b:"+(a>b));
System.out.println("a<b:"+(a<b));
System.out.println("a>=b:"+(a>=b));
System.out.println("a<=b:"+(a<=b));

boolean x=true, y=false;
System.out.println("\n Logical Operators:");
System.out.println("x&&y:"+(x&&y));
System.out.println("x||y:"+(x||y));
System.out.println("!x:"+(!x));

System.out.println("\n Bitwise Operators:");
System.out.println("a&b="+(a&b));
System.out.println("a|b="+(a|b));
System.out.println("a^b="+(a^b));
System.out.println("~a="+(~a));
System.out.println("a<<2"+(a<<2));
System.out.println("a>>2"+(a>>2));

int c=10;
System.out.println("\n Assignment Operators:");
c+=5;System.out.println("c+=5->"+c);
c-=3;System.out.println("c-=3->"+c);
c*=2;System.out.println("c*=2->"+c);
c/=4;System.out.println("c/=4->"+c);
c%=3;System.out.println("c%=3->"+c);

System.out.println();
	}

}
