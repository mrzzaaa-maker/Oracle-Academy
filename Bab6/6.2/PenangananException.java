import java.util.InputMismatchException;
import java.util.Scanner;

public class PenangananException {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String str = "Hello World!";
        for (int i = 0; i < 4; i++) {
            System.out.println(str);
        }

        try {
            System.out.print("\nMasukkan angka pembilang: ");
            int a = input.nextInt();
            System.out.print("Masukkan angka penyebut: ");
            int b = input.nextInt();

            int hasil = a / b;
            System.out.println("Hasil pembagian: " + hasil);
        } catch (ArithmeticException e) {
            System.out.println("Exception tertangani: Tidak dapat membagi dengan nol! (" + e.getMessage() + ")");
        } catch (InputMismatchException e) {
            System.out.println("Exception tertangani: Input harus berupa bilangan bulat!");
        }

        input.close();
    }
}
