package booktracker;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {
        DB db = new DB();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- BookTracker ---");
            System.out.println("1) Add a user");
            System.out.println("2) Show reading habits for a user");
            System.out.println("3) Change a book title");
            System.out.println("4) Delete a reading habit");
            System.out.println("5) Mean age of all users");
            System.out.println("6) How many users read a specific book");
            System.out.println("7) Total pages read by everyone");
            System.out.println("8) Users who read more than one book");
            System.out.println("9) Add Name column to User table");
            System.out.println("0) Exit");
            System.out.print("Pick: ");

            int choice = Integer.parseInt(sc.nextLine());
            if (choice == 0) break;

            if (choice == 1) {
                System.out.print("User ID: ");      int id  = Integer.parseInt(sc.nextLine());
                System.out.print("Age: ");          int age = Integer.parseInt(sc.nextLine());
                System.out.print("Gender (m/f): "); String g = sc.nextLine();
                db.addUser(id, age, g);

            } else if (choice == 2) {
                System.out.print("User ID: ");
                db.showHabits(Integer.parseInt(sc.nextLine()));

            } else if (choice == 3) {
                System.out.print("Current title: "); String old = sc.nextLine();
                System.out.print("New title: ");     String nw  = sc.nextLine();
                db.changeTitle(old, nw);

            } else if (choice == 4) {
                System.out.print("Habit ID to delete: ");
                db.deleteHabit(Integer.parseInt(sc.nextLine()));

            } else if (choice == 5) db.meanAge();
            else if (choice == 6) {
                System.out.print("Book title: ");
                db.usersForBook(sc.nextLine());

            } else if (choice == 7) db.totalPages();
            else if (choice == 8) db.usersMultipleBooks();
            else if (choice == 9) db.addNameColumn();
            else System.out.println("Invalid option, try again.");
        }

        System.out.println("Bye!");
    }
}
