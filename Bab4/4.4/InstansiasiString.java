public class InstansiasiString {
    public static void main(String[] args) {
        String myString1 = "abc";

        String myString2 = new String("abc");

        String myString3;
        myString3 = "abc";

        System.out.println("Cara 1: " + myString1);
        System.out.println("Cara 2: " + myString2);
        System.out.println("Cara 3: " + myString3);
    }
}
