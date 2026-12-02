package view;

import java.util.List;
import java.util.Scanner;
import model.Task;
import model.TaskObserver;

/** VIEW: console UI. It is an OBSERVER, so it refreshes itself automatically. */
public class ConsoleView implements TaskObserver {
    private final Scanner in = new Scanner(System.in);

    @Override
    public void onTasksChanged(List<Task> tasks, String message) {
        System.out.println("\n>> " + message);
        showTasks(tasks);
    }

    public void showTasks(List<Task> tasks) {
        System.out.println("---------------- TASKS ----------------");
        if (tasks.isEmpty()) System.out.println("(no tasks)");
        tasks.forEach(System.out::println);
        System.out.println("---------------------------------------");
    }

    public void showMenu() {
        System.out.println("\n1) Add  2) Complete  3) Delete  4) Export PDF  0) Quit");
    }

    public String ask(String question) {
        System.out.print(question + " ");
        return in.hasNextLine() ? in.nextLine().trim() : "0";
    }

    public void showError(String msg) { System.out.println("[!] " + msg); }
    public void showInfo(String msg)  { System.out.println("[i] " + msg); }
}
