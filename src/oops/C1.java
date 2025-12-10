package oops;

class C1{
C1(){
	System.out.println("constructor");
}
C1 (int a){
	System.out.println("constructor"+a);
	
}
void M1() {
	System.out.println("class 1");
}
}
class class_C1{
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C1 obj=new C1(5);
		C1 obj1=new C1();
		obj.M1();

	}

}
