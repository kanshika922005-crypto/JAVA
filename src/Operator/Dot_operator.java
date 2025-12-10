package Operator;
class Dog{
	String name="puppy";
	void barks() {
		System.out.println("barking...");
	}
}
public class Dot_operator {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog D=new Dog();
		System.out.println(D.name);
		D.barks();
		System.out.println("Hello");

	}

}
