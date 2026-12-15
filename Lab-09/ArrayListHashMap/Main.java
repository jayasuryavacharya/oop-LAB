import java.util.*;

class Student {
    String USN, name, branch;
    double CGPA;

    Student(String USN, String name, String branch, double CGPA) {
        this.USN = USN;
        this.name = name;
        this.branch = branch;
        this.CGPA = CGPA;
    }

    void display() {
        System.out.println(USN + " " + name + " " + branch + " " + CGPA);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> list = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();

        int ch;
        do {
            System.out.println("\n1.Add Student");
            System.out.println("2.Display All Students");
            System.out.println("3.Search by USN");
            System.out.println("4.Exit");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine();

                    if (map.containsKey(usn)) {
                        System.out.println("Student already exists");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine();

                    Student s = new Student(usn, name, branch, cgpa);
                    list.add(s);
                    map.put(usn, s);

                    System.out.println("Student registered successfully");
                    break;

                case 2:
                    if (list.isEmpty())
                        System.out.println("No student records found");
                    else {
                        for (Student st : list)
                            st.display();
                    }
                    break;

                case 3:
                    System.out.print("Enter USN: ");
                    usn = sc.nextLine();

                    if (map.containsKey(usn))
                        map.get(usn).display();
                    else
                        System.out.println("Student not found");
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (ch != 4);

        sc.close();
    }
}