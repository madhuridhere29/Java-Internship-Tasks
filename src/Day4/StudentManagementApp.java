package Day4;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class StudentManagementApp {

    // Student class represents one student record.
    static class Student {
        int id;
        String name;
        double marks;

        Student(int id, String name, double marks) {
            this.id = id;
            this.name = name.trim();
            this.marks = marks;
        }

        @Override
        public String toString() {
            return "ID: " + id + " | Name: " + name + " | Marks: " + marks;
        }
    }

    static ArrayList<Student> students = new ArrayList<>();
    static HashMap<Integer, Student> studentMap = new HashMap<>();
    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "students.txt";

    // Add a record to both ArrayList and HashMap.
    static void addStudent() {
        try {
            System.out.print("Enter student ID: ");
            int id = Integer.parseInt(sc.nextLine().trim());

            if (studentMap.containsKey(id)) {
                System.out.println("This ID already exists.");
                return;
            }

            System.out.print("Enter student name: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty.");
                return;
            }

            System.out.print("Enter marks (0 to 100): ");
            double marks = Double.parseDouble(sc.nextLine().trim());

            if (marks < 0 || marks > 100) {
                System.out.println("Marks must be between 0 and 100.");
                return;
            }

            Student s = new Student(id, name, marks);
            students.add(s);
            studentMap.put(id, s);
            System.out.println("Student added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Enter a valid number.");
        }
    }

    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\\n--- Student Records ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    static void searchById() {
        try {
            System.out.print("Enter student ID to search: ");
            int id = Integer.parseInt(sc.nextLine().trim());
            Student s = studentMap.get(id);

            if (s != null) {
                System.out.println("Record found: " + s);
            } else {
                System.out.println("Student not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID. Please enter a number.");
        }
    }

    static void searchByName() {
        System.out.print("Enter name to search: ");
        String searchName = sc.nextLine().trim();

        List<Student> result = students.stream()
                .filter(s -> s.name.equalsIgnoreCase(searchName))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Student not found.");
        } else {
            result.forEach(System.out::println);
        }
    }

    static void sortByName() {
        students.sort(Comparator.comparing(
                s -> s.name.toLowerCase()
        ));
        System.out.println("Students sorted by name.");
        displayStudents();
    }

    static void sortByMarks() {
        students.sort(Comparator.comparingDouble(s -> s.marks));
        System.out.println("Students sorted by marks (lowest to highest).");
        displayStudents();
    }

    // Java Streams example: calculate average marks.
    static void showAverageMarks() {
        if (students.isEmpty()) {
            System.out.println("No records available.");
            return;
        }

        double average = students.stream()
                .mapToDouble(s -> s.marks)
                .average()
                .orElse(0.0);

        System.out.printf("Average marks: %.2f%n", average);
    }

    // File handling: save records in a text file.
    static void saveToFile() {
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                writer.write(s.id + "|" + s.name + "|" + s.marks);
                writer.newLine();
            }
            System.out.println("Records saved to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error while saving file: " + e.getMessage());
        }
    }

    // File handling: load records from a text file.
    static void loadFromFile() {
        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_NAME))) {
            students.clear();
            studentMap.clear();

            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\\\|");
                if (data.length == 3) {
                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    double marks = Double.parseDouble(data[2]);

                    Student s = new Student(id, name, marks);
                    students.add(s);
                    studentMap.put(id, s);
                }
            }
            System.out.println("Records loaded successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("File not found. Save records first.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error while loading records: " + e.getMessage());
        }
    }

    // Array example: store a small set of marks and calculate total.
    static void demonstrateArray() {
        int[] sampleMarks = {75, 80, 90};
        int total = 0;

        for (int mark : sampleMarks) {
            total += mark;
        }
        System.out.println("Array marks: " + Arrays.toString(sampleMarks));
        System.out.println("Total of array marks: " + total);
    }

    public static void main(String[] args) {
        int choice = 0;

        do {
            System.out.println("\\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Search Student by Name");
            System.out.println("5. Sort Students by Name");
            System.out.println("6. Sort Students by Marks");
            System.out.println("7. Show Average Marks (Streams)");
            System.out.println("8. Save Records to File");
            System.out.println("9. Load Records from File");
            System.out.println("10. Demonstrate Array");
            System.out.println("11. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {
                    case 1: addStudent(); break;
                    case 2: displayStudents(); break;
                    case 3: searchById(); break;
                    case 4: searchByName(); break;
                    case 5: sortByName(); break;
                    case 6: sortByMarks(); break;
                    case 7: showAverageMarks(); break;
                    case 8: saveToFile(); break;
                    case 9: loadFromFile(); break;
                    case 10: demonstrateArray(); break;
                    case 11: System.out.println("Thank you. Program closed."); break;
                    default: System.out.println("Invalid choice. Select 1 to 11.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid menu number.");
            }

        } while (choice != 11);

        sc.close();
    }
}
