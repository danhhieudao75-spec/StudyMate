import java.util.ArrayList;
import java.util.Scanner;

public class StudyMate {
    static ArrayList<String> tasks = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n1.Add  2.View  3.Edit  4.Delete  5.Timer  0.Exit");
            System.out.print("Choose: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1 -> add();
                case 2 -> view();
                case 3 -> edit();
                case 4 -> delete();
                case 5 -> timer();
                case 0 -> System.out.println("Bye!");
                default -> System.out.println("Invalid");
            }
        } while (choice != 0);
    }

    static void add() {
        System.out.print("Enter task name: ");
        String t = sc.nextLine().trim();
        if (!t.isEmpty()) {
            tasks.add(t);
            System.out.println("Added.");
        } else System.out.println("Empty, not added.");
    }

    static void view() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks.");
            return;
        }
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i+1) + ". " + tasks.get(i));
        }
    }

    static void edit() {
        view();
        if (tasks.isEmpty()) return;
        System.out.print("Task number to edit: ");
        int n = Integer.parseInt(sc.nextLine()) - 1;
        if (n < 0 || n >= tasks.size()) { System.out.println("Invalid number."); return; }
        System.out.print("New name: ");
        String nv = sc.nextLine().trim();
        if (!nv.isEmpty()) {
            tasks.set(n, nv);
            System.out.println("Updated.");
        } else System.out.println("Empty, not changed.");
    }

    static void delete() {
        view();
        if (tasks.isEmpty()) return;
        System.out.print("Task number to delete: ");
        int n = Integer.parseInt(sc.nextLine()) - 1;
        if (n < 0 || n >= tasks.size()) { System.out.println("Invalid number."); return; }
        tasks.remove(n);
        System.out.println("Deleted.");
    }

    static void timer() {
        System.out.print("Seconds to study: ");
        int s = Integer.parseInt(sc.nextLine());
        if (s <= 0) { System.out.println("Must be >0."); return; }
        System.out.println("Start...");
        try {
            for (int i = s; i > 0; i--) {
                System.out.print(i + "s ");
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) { System.out.println("Interrupted."); }
        System.out.println("\nTime's up!");
    }
}
