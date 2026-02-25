import java.io.*;
import java.util.Scanner;

public class FileHandling {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== FILE HANDLING UTILITY =====");
            System.out.println("1. Create File");
            System.out.println("2. Write to File");
            System.out.println("3. Read from File");
            System.out.println("4. Modify (Append) File");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    createFile();
                    break;
                case 2:
                    writeFile();
                    break;
                case 3:
                    readFile();
                    break;
                case 4:
                    modifyFile();
                    break;
                case 5:
                    System.out.println("Exiting Program...");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }

    // 1️⃣ Create File
    public static void createFile() {
        try {
            System.out.print("Enter file name: ");
            String fileName = sc.nextLine();

            File file = new File(fileName);

            if (file.createNewFile()) {
                System.out.println("File created successfully.");
            } else {
                System.out.println("File already exists.");
            }

        } catch (IOException e) {
            System.out.println("Error creating file.");
        }
    }

    // 2️⃣ Write to File
    public static void writeFile() {
        try {
            System.out.print("Enter file name: ");
            String fileName = sc.nextLine();

            FileWriter writer = new FileWriter(fileName);
            System.out.println("Enter content to write:");
            String content = sc.nextLine();

            writer.write(content);
            writer.close();

            System.out.println("Data written successfully.");

        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }
    }

    // 3️⃣ Read File
    public static void readFile() {
        try {
            System.out.print("Enter file name: ");
            String fileName = sc.nextLine();

            File file = new File(fileName);
            Scanner reader = new Scanner(file);

            System.out.println("\nFile Content:");
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }

            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }

    // 4️⃣ Modify (Append) File
    public static void modifyFile() {
        try {
            System.out.print("Enter file name: ");
            String fileName = sc.nextLine();

            FileWriter writer = new FileWriter(fileName, true); // true = append mode
            System.out.println("Enter content to append:");
            String content = sc.nextLine();

            writer.write("\n" + content);
            writer.close();

            System.out.println("File modified successfully.");

        } catch (IOException e) {
            System.out.println("Error modifying file.");
        }
    }
}