public class TestStudentGPA {
    public static void main(String[] args) {
        StudentGPA s1 = new StudentGPA("Mary Jones", 14, 46);
        StudentGPA s2 = new StudentGPA("John Stiner", 60, 173);
        StudentGPA s3 = new StudentGPA("Ari Samala", 31, 69);

        System.out.printf("%s - Kredit: %d, Poin Mutu: %.1f, IP: %.2f%n", s1.getNama(), s1.getKredit(), s1.getPoinMutu(), s1.getIP());
        System.out.printf("%s - Kredit: %d, Poin Mutu: %.1f, IP: %.2f%n", s2.getNama(), s2.getKredit(), s2.getPoinMutu(), s2.getIP());
        System.out.printf("%s (Awal) - Kredit: %d, Poin Mutu: %.1f, IP: %.2f%n", s3.getNama(), s3.getKredit(), s3.getPoinMutu(), s3.getIP());

        s3.tambahKelas(13, 52);
        System.out.printf("%s (Setelah Update) - Kredit: %d, Poin Mutu: %.1f, IP: %.2f%n", s3.getNama(), s3.getKredit(), s3.getPoinMutu(), s3.getIP());
    }
}
