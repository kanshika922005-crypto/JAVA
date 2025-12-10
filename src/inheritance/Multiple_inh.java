package inheritance;
interface A{
	void showA();
}
interface B{
	void showB();
}
class C implements A,B {
	public void showA() {
		System.out.println("This is from A");
	}
	public void showB() {
		System.out.println("This is from B");
	}
	public void showC() {
		System.out.println("This is from C");
	}
}
public class Multiple_inh {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
C obj=new C ();
obj.showA();
obj.showB();
obj.showC();
	}

}
