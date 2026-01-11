import java.util.Scanner;

class Student {
    int id;
    String name;
    double english, math, agriculture, chemistry, physics, biology;

    public Student(int id, String name, double english, double math,
                   double agriculture, double chemistry, double physics, double biology) {
        this.id = id;
        this.name = name;
        this.english = english;
        this.math = math;
        this.agriculture = agriculture;
        this.chemistry = chemistry;
        this.physics = physics;
        this.biology = biology;
    }

    public void display() {
        double total = english + math + agriculture + chemistry + physics + biology;
        double average = total / 6;

        System.out.println("\n--- STUDENT REPORT CARD ---");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("English: " + english);
        System.out.println("Math: " + math);
        System.out.println("Agriculture: " + agriculture);
        System.out.println("Chemistry: " + chemistry);
        System.out.println("Physics: " + physics);
        System.out.println("Biology: " + biology);
        System.out.println("Average: " + average);

        if (average >= 75) {
            System.out.println("Grade: A");
        } else if (average >= 60) {
            System.out.println("Grade: B");
        } else if (average >= 50) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: Fail");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter student ID: ");
        int id = sc.nextInt();

        System.out.print("English marks: ");
        double english = sc.nextDouble();

        System.out.print("Math marks: ");
        double math = sc.nextDouble();

        System.out.print("Agriculture marks: ");
        double agriculture = sc.nextDouble();

        System.out.print("Chemistry marks: ");
        double chemistry = sc.nextDouble();

        System.out.print("Physics marks: ");
        double physics = sc.nextDouble();

        System.out.print("Biology marks: ");
        double biology = sc.nextDouble();

        Student student = new Student(
            id, name, english, math, agriculture, chemistry, physics, biology
        );

        student.display();
        sc.close();
    }
}
