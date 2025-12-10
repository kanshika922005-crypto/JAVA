package interfaces;
interface vehicle{
	void start();
	abstract void new1();
	default void normal() {
		System.out.println("default");
	}
	static void n3() {
		System.out.println("static method");
	}
}
class Car implements vehicle{
	public void start() {
		System.out.println("Car is starting");
	}
	public void new1() {
	}
public class Intro_interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
vehicle V=new Car();
V.start();
Car C=new Car ();
C.start();
V.normal();
	}
}
}
