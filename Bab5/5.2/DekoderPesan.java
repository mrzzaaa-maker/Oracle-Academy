import java.util.Scanner;

public class DekoderPesan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StringBuilder pesan = new StringBuilder();
        int count = 0;

        System.out.println("Masukkan 10 angka kode (1-7) satu per satu:");
        while (count < 10) {
            System.out.print("Angka ke-" + (count + 1) + ": ");
            int kode = input.nextInt();

            switch (kode) {
                case 1: pesan.append("D"); count++; break;
                case 2: pesan.append("W"); count++; break;
                case 3: pesan.append("E"); count++; break;
                case 4: pesan.append("L"); count++; break;
                case 5: pesan.append("H"); count++; break;
                case 6: pesan.append("O"); count++; break;
                case 7: pesan.append("R"); count++; break;
                default:
                    System.out.println("Angka belum terpecahkan! Masukkan angka baru (1-7).");
            }
        }

        System.out.println("Pesan yang diuraikan: " + pesan.toString());
        input.close();
    }
}
