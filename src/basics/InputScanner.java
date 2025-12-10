package basics;
import java.util.Scanner;

public class InputScanner {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // surname
        System.out.print("Enter your surname: ");
        String surname = sc.nextLine();

        // name
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        // age
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        // float
        System.out.print("Enter a float value: ");
        float f = sc.nextFloat();

        // double
        System.out.print("Enter a double value: ");
        double d = sc.nextDouble();

        // short
        System.out.print("Enter a short value: ");
        short s = sc.nextShort();

        // byte
        System.out.print("Enter a byte value: ");
        byte b = sc.nextByte();

        // OUTPUT
        System.out.println("\n--- Output ---");
        System.out.println("Surname: " + surname);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Float Value: " + f);
        System.out.println("Double Value: " + d);
        System.out.println("Short Value: " + s);
        System.out.println("Byte Value: " + b);

        sc.close();
    }
}
