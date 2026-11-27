import java.util.Scanner;

public class PerjalananSekolah {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlahOrang, jumlahBus, jumlahVan;

        System.out.print("Masukkan jumlah orang yang mendaftar: ");
        jumlahOrang = input.nextInt();

        jumlahBus = jumlahOrang / 45;
        jumlahVan = jumlahOrang % 45;

        System.out.println("Jumlah bus yang diperlukan: " + jumlahBus);
        System.out.println("Jumlah orang yang naik van: " + jumlahVan);

        input.close();
    }
}
