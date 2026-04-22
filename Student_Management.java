package student_management;

import java.util.Scanner;

public class Student_Management {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        StudentSystem ss = new StudentSystem();

        int x = 0;
        while (x != 5) {
            System.out.println("choose from the list : \n"
                    + "1- Add Student\n"
                    + "2- Print Students\n"
                    + "3- Search by ID\n"
                    + "4- Add Bonus\n"
                    + "5- Exit");
            x = in.nextInt();

            switch (x) {
                case 1:
                    System.out.println("how many students?");
                    int n = in.nextInt();

                    for (int i = 0; i < n; i++) {
                        System.out.print("Enter name: ");
                        String name = in.next();

                        System.out.print("Enter id: ");
                        int id = in.nextInt();

                        System.out.print("Enter grade: ");
                        double grade = in.nextDouble();

                        Student s = new Student(name, id, grade);
                        ss.Addstudent(s);
                    }
                    break;

                case 2:
                    ss.printstudents();
                    break;
                    
                case 3:
                    System.out.println("Enter id = ");
                    int id =in.nextInt();
                    ss.Searchbyid(id);
                    break;    
                case 4:
                    System.out.println("Enter id who will get the bouns= ");
                    id =in.nextInt();
                    System.out.println("Enter the value of the bouns : ");
                    double bouns =in.nextDouble();
                    ss.addbouns(id, bouns);
            }

        }

    }

}
