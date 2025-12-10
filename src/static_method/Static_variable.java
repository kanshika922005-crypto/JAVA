package static_method;

class Car {
	static int wheels=4;
	String colour;
	int wheels2=2;
}
class mathutil{
	static int square(int x) {
		return x*x;
	}
}
public class Static_variable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int result=mathutil.square(5);
System.out.println(result);
System.out.println("main method for static block");
System.out.println(Car.wheels);
Car obj=new Car();
System.out.println(obj.wheels2);
	
	}

}
