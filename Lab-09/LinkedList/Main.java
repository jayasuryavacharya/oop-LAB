import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> route = new LinkedList<>();
        int ch, pos;

        do {
            System.out.println("\n1.Add Beginning");
            System.out.println("2.Add End");
            System.out.println("3.Add at Position");
            System.out.println("4.Remove by Name");
            System.out.println("5.Remove by Position");
            System.out.println("6.Search Stop");
            System.out.println("7.Display Route");
            System.out.println("8.Exit");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Enter stop: ");
                    route.addFirst(sc.nextLine());
                    System.out.println("Stop added successfully");
                    break;

                case 2:
                    System.out.print("Enter stop: ");
                    route.addLast(sc.nextLine());
                    System.out.println("Stop added successfully");
                    break;

                case 3:
                    System.out.print("Enter position: ");
                    pos = sc.nextInt();
                    sc.nextLine();
                    if (pos >= 1 && pos <= route.size() + 1) {
                        System.out.print("Enter stop: ");
                        route.add(pos - 1, sc.nextLine());
                        System.out.println("Stop added successfully");
                    } else
                        System.out.println("Invalid position");
                    break;

                case 4:
                    System.out.print("Enter stop name: ");
                    String name = sc.nextLine();
                    if (route.remove(name))
                        System.out.println("Stop removed successfully");
                    else
                        System.out.println("Stop not found");
                    break;

                case 5:
                    System.out.print("Enter position: ");
                    pos = sc.nextInt();
                    if (pos >= 1 && pos <= route.size()) {
                        route.remove(pos - 1);
                        System.out.println("Stop removed successfully");
                    } else
                        System.out.println("Invalid position");
                    break;

                case 6:
                    System.out.print("Enter stop name: ");
                    name = sc.nextLine();
                    if (route.contains(name))
                        System.out.println("Stop found at position: " +
                                (route.indexOf(name) + 1));
                    else
                        System.out.println("Stop not found");
                    break;

                case 7:
                    System.out.println("Bus Route: " + route);
                    break;

                case 8:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (ch != 8);

        sc.close();
    }
}