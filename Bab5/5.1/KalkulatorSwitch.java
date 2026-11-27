import java.util.Scanner;

public class KalkulatorSwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama: ");
        double num1 = input.nextDouble();

        System.out.print("Masukkan bilangan kedua: ");
        double num2 = input.nextDouble();

        System.out.print("Masukkan operator (*, +, /, %, -): ");
        char operator = input.next().charAt(0);

        switch (operator) {
            case '+':
                System.out.println("Hasil: " + (num1 + num2));
                break;
            case '-':
                System.out.println("Hasil: " + (num1 - num2));
                break;
            case '*':
                System.out.println("Hasil: " + (num1 * num2));
                break;
            case '/':
                if (num2 != 0) {
                    System.out.println("Hasil: " + (num1 / num2));
                } else {
                    System.out.println("Error: Pembagian dengan nol tidak diizinkan.");
                }
                break;
            case '%':
                if (num2 != 0) {
                    System.out.println("Hasil: " + (num1 % num2));
                } else {
                    System.out.println("Error: Modulo dengan nol tidak diizinkan.");
                }
                break;
            default:
                System.out.println("Operator tidak valid!");
        }

        input.close();
    }
}
