package polimorphism;
class Animal{
	String name="animal";
	public void sound() {
		System.out.println("animal make sound");
		
	}
}
class Dog extends Animal{
	String name="dog";
	public void sound() {
		super.sound();
		System.out.println("dog barks");
	}
	void printInfo() {
		System.out.println("Parent name:"+super.name);
		super.sound();
		System.out.println("Child name:"+super.name);
		sound();
	}
}
public class Method_Override {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Dog dog=new Dog();
dog.sound();
dog.printInfo();

	}
}

