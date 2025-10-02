import java.util.Scanner;

public class AreaOfCircle {
    public static void main(String[] args) {
        System.out.print("Enter a Radius:");
        Scanner sc = new Scanner(System.in); 
        double radius = sc.nextDouble();     
        double area = 3.14159 * radius * radius;
        System.out.println("Area of circle is: " + area);
    }
}
