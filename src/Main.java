import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter real part : ");
        int r1 = scanner.nextInt();
        System.out.println("Enter imaginary part : ");
        int i1 = scanner.nextInt();

        System.out.println("Enter real part : ");
        int r2 = scanner.nextInt();
        System.out.println("Enter imaginary part : ");
        int i2 = scanner.nextInt();

        int r3;
        int i3;
        r3 = (r1 + r2);
        i3 = (i1 + i2);

        System.out.println("First Complex numbers : " + r1 + " + " + i1 + "i");
        System.out.println("First Complex numbers : " + r2 + " + " + i2 + "i");
        System.out.println("Sum of complex numbers : " + r3 + " + " + i3 + "i");
    }
}