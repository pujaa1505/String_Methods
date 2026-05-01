import java.util.*;

class scanner{
    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);

        System.out.println("Enter Name : ");
        String name = a.nextLine();

        System.out.println("Enter age : ");
        int age = a.nextInt();

        a.nextLine(); 

        System.out.println("Enter college name : ");
        String college_name = a.nextLine();

        System.out.println("Enter department : ");
        String department = a.nextLine();

        System.out.println("Enter roll no : ");
        int roll_no = a.nextInt();

        System.out.println("Enter sem1 mark : ");
        int sem1 = a.nextInt();

        System.out.println("Enter sem2 mark : ");
        int sem2 = a.nextInt();

        float average_mark = (sem1 + sem2) / 2.0f;

        System.out.println("Enter a long number: ");
        long number = a.nextLong();

        System.out.println("Enter a double number: ");
        double number1 = a.nextDouble();

        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("College: " + college_name);
        System.out.println("Department: " + department);
        System.out.println("Roll No: " + roll_no);
        System.out.println("Sem1: " + sem1);
        System.out.println("Sem2: " + sem2);
        System.out.println("Average: " + average_mark);
        System.out.println("Long number: " + number);
        System.out.println("Double number: " + number1);
    }
}
