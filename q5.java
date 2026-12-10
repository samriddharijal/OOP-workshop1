package w1;

import java.util.Scanner;

public class q5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the length of one side: ");
        double side = scanner.nextDouble();

        double area = side * side;
        System.out.println("Area of square: " + area);

        scanner.close();
    }
}


