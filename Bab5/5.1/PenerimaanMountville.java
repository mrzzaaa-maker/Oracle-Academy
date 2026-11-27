import java.util.Scanner;

public class PenerimaanMountville {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Apakah peringkat 1 atau 2 (valedictorian/salutatorian)? (true/false): ");
        boolean topRank = input.nextBoolean();

        System.out.print("Masukkan jumlah siswa di sekolah: ");
        int jumlahSiswa = input.nextInt();

        System.out.print("Masukkan nilai GPA: ");
        double gpa = input.nextDouble();

        System.out.print("Masukkan skor SAT: ");
        int sat = input.nextInt();

        boolean diterima = (topRank && jumlahSiswa >= 1400)
                || (gpa >= 4.0 && sat >= 1100)
                || (gpa >= 3.5 && sat >= 1300)
                || (gpa >= 3.0 && sat >= 1500);

        if (diterima) {
            System.out.println("Selamat! Mahasiswa DITERIMA di Mountville University.");
        } else {
            System.out.println("Maaf, mahasiswa BELUM MEMENUHI SYARAT penerimaan.");
        }

        input.close();
    }
}
