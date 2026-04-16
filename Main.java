import java.util.*;

public class Main {

    static HashMap<String, Student> studentMap = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. Edit student");
            System.out.println("3. Remove student");
            System.out.println("4. Find students");
            System.out.println("5. Sort students by grade");
            System.out.println("6. Show list");
            System.out.println("0. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    editStudent();
                    break;
                case 3:
                    deleteStudent();
                    break;
                case 4:
                    findStudent();
                    break;
                case 5:
                    sortStudent();
                    break;
                case 6:
                    showStudents();
                    break;
                case 0:
                    System.out.println("Exit the program.");
                    return;
                default:
                    System.out.println("Invalid selection!");
            }
        }
    }

    // Thêm sinh viên
    static void addStudent() {

        System.out.print("Enter student ID: ");
        String id = sc.nextLine();

        if (studentMap.containsKey(id)) {
            System.out.println("The student ID already exists!");
            return;
        }

        System.out.print("Enter your full name: ");
        String name = sc.nextLine();

        System.out.print("Enter your score: ");
        double score = sc.nextDouble();
        sc.nextLine();

        Student sv = new Student(id, name, score);
        studentMap.put(id, sv);

        System.out.println("More students succeed!");
    }

    // Sửa sinh viên
    static void editStudent() {

        System.out.print("Enter the student ID that needs editing: ");
        String id = sc.nextLine();

        Student sv = studentMap.get(id);

        if (sv == null) {
            System.out.println("No students found!");
            return;
        }

        System.out.print("Enter a new name: ");
        String name = sc.nextLine();

        System.out.print("Enter a new location: ");
        double score = sc.nextDouble();
        sc.nextLine();

        sv.setName(name);
        sv.setScore(score);

        System.out.println("Update successful!");
    }

    // Xóa sinh viên
    static void deleteStudent() {

        System.out.print("Enter the student ID you want to delete: ");
        String id = sc.nextLine();

        if (studentMap.remove(id) != null) {
            System.out.println("Deletion successful!");
        } else {
            System.out.println("No students found!");
        }
    }

    // Tìm sinh viên
    static void findStudent() {

        System.out.print("Enter the student ID you are looking for:");
        String id = sc.nextLine();

        Student sv = studentMap.get(id);

        if (sv != null) {
            System.out.println(sv);
        } else {
            System.out.println("No students found!");
        }
    }

    // Hiển thị danh sách
    static void showStudents() {

        if (studentMap.isEmpty()) {
            System.out.println("The list is empty!");
            return;
        }

        for (Student sv : studentMap.values()) {
            System.out.println(sv);
        }
    }

    // Sắp xếp theo điểm
    static void sortStudent() {

        if (studentMap.isEmpty()) {
            System.out.println("The list is empty!");
            return;
        }

        List<Student> list = new ArrayList<>(studentMap.values());

        list.sort(Comparator.comparingDouble(Student::getScore).reversed());

        System.out.println("The list after sorting:");

        for (Student sv : list) {
            System.out.println(sv);
        }
    }
}