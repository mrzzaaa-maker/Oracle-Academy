import java.util.Scanner;

public class OperasiMatriks {
    public static void inputMatriks(Scanner sc, int[][] m, String nama) {
        System.out.println("Masukkan elemen Matriks " + nama + " (" + m.length + "x" + m[0].length + "):");
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                System.out.print(nama + "[" + i + "][" + j + "] = ");
                m[i][j] = sc.nextInt();
            }
        }
    }

    public static int[][] tambahMatriks(int[][] a, int[][] b) {
        int n = a.length;
        int[][] hasil = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                hasil[i][j] = a[i][j] + b[i][j];
            }
        }
        return hasil;
    }

    public static int[][] kurangMatriks(int[][] a, int[][] b) {
        int n = a.length;
        int[][] hasil = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                hasil[i][j] = a[i][j] - b[i][j];
            }
        }
        return hasil;
    }

    public static int[][] kaliMatriks(int[][] a, int[][] b) {
        int n = a.length;
        int[][] hasil = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    hasil[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return hasil;
    }

    public static void cetakMatriks(int[][] m, String judul) {
        System.out.println(judul);
        for (int[] baris : m) {
            for (int val : baris) {
                System.out.printf("%5d", val);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Pilih ukuran matriks persegi (2 untuk 2x2, 3 untuk 3x3): ");
        int ukuran = sc.nextInt();
        if (ukuran != 2 && ukuran != 3) {
            ukuran = 2;
        }

        int[][] matriksA = new int[ukuran][ukuran];
        int[][] matriksB = new int[ukuran][ukuran];
        char pilihan;

        do {
            System.out.println("\n=== MENU OPERASI MATRIKS ===");
            System.out.println("a. Masukkan Matriks A");
            System.out.println("b. Masukkan Matriks B");
            System.out.println("c. Tampilkan A + B");
            System.out.println("d. Tampilkan A - B");
            System.out.println("e. Tampilkan A * B");
            System.out.println("f. Keluar");
            System.out.print("Pilih menu (a-f): ");
            pilihan = Character.toLowerCase(sc.next().charAt(0));

            switch (pilihan) {
                case 'a':
                    inputMatriks(sc, matriksA, "A");
                    break;
                case 'b':
                    inputMatriks(sc, matriksB, "B");
                    break;
                case 'c':
                    cetakMatriks(tambahMatriks(matriksA, matriksB), "Hasil A + B:");
                    break;
                case 'd':
                    cetakMatriks(kurangMatriks(matriksA, matriksB), "Hasil A - B:");
                    break;
                case 'e':
                    cetakMatriks(kaliMatriks(matriksA, matriksB), "Hasil A * B:");
                    break;
                case 'f':
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 'f');

        sc.close();
    }
}
