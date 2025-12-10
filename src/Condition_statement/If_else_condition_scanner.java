package Condition_statement;
import java.util.Scanner;
public class If_else_condition_scanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner obj=new Scanner(System.in);
System.out.println("Enter the number:");
int x=obj.nextInt();
if(x==10)
{
	System.out.println(x+"Can proceed");
}
else
{
	System.out.println(x+"Can't procced sorry");
}
	}

}
