import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();

        System.out.println("===== ADD TASKS =====");

        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter Task " + i + ": ");
            String task = input.nextLine();
            tasks.add(task);
        }

        System.out.println("\n===== TASK LIST =====");

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }

        try {
            FileWriter writer = new FileWriter("task.txt");

            for (String task : tasks) {
                writer.write(task + "\n");
            }

            writer.close();

            System.out.println("\nTasks saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving tasks.");
        }

        System.out.println("\n===== TASKS LOADED FROM FILE =====");

        try {
            BufferedReader reader = new BufferedReader(
                new FileReader("task.txt")
            );

            String task;
            int number = 1;

            while ((task = reader.readLine()) != null) {
                System.out.println(number + ". " + task);
                number++;
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error reading tasks.");
        }

        input.close();
    }
}
