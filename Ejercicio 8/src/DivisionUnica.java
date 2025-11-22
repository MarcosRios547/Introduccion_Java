import java.util.Scanner;

public class DivisionUnica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        int num1 = scanner.nextInt();

        System.out.print("Ingrese el segundo número: ");
        int num2 = scanner.nextInt();

        int divisionEntera = num1 / num2;

        double divisionDouble = (double) num1 / (double) num2;

        System.out.println("Resultado usando int: " + divisionEntera);
        System.out.println("Resultado usando double: " + divisionDouble);
    }
}
