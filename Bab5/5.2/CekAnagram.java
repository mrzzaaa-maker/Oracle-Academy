import java.util.Arrays;
import java.util.Scanner;

public class CekAnagram {
    public static boolean isAnagram(String s1, String s2) {
        String bersih1 = s1.replaceAll("[^a-zA-Z]", "").toLowerCase();
        String bersih2 = s2.replaceAll("[^a-zA-Z]", "").toLowerCase();

        if (bersih1.length() != bersih2.length()) {
            return false;
        }

        char[] arr1 = bersih1.toCharArray();
        char[] arr2 = bersih2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan string pertama: ");
        String str1 = input.nextLine();

        System.out.print("Masukkan string kedua: ");
        String str2 = input.nextLine();

        if (isAnagram(str1, str2)) {
            System.out.println("Hasil: Kedua string adalah ANAGRAM.");
        } else {
            System.out.println("Hasil: Kedua string BUKAN anagram.");
        }

        input.close();
    }
}
