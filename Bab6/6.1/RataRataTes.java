import java.util.Scanner;

public class RataRataTes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] nilaiTes = new double[5];
        double total = 0;

        for (int i = 0; i < nilaiTes.length; i++) {
            System.out.print("Masukkan nilai tes ke-" + (i + 1) + " (0-100): ");
            nilaiTes[i] = input.nextDouble();
            total += nilaiTes[i];
        }

        double rataRata = total / nilaiTes.length;
        System.out.println("Rata-rata nilai mahasiswa: " + rataRata);

        input.close();
    }
}
