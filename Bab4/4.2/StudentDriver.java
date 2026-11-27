public class StudentDriver {
    public static void main(String[] args) {
        Student student1 = new Student();

        student1.fName = "Lisa";
        student1.lName = "Palombo";
        student1.stuId = "123456789";
        student1.stuStatus = "Active";

        System.out.println("Student Name: " + student1.fName + " " + student1.lName);
        System.out.println("Student ID: " + student1.stuId);
        System.out.println("Student Status: " + student1.stuStatus);
    }
}
