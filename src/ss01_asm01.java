import java.util.Scanner;

public class ss01_asm01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter radius of a circle:");
        double radius = Double.parseDouble(sc.nextLine());
        sc.close();

        double area = Math.PI * radius * radius;
        System.out.println("The area of the circle is " + Math.round(area * 100) / 100.0);
    }
}
