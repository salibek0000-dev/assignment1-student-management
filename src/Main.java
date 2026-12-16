import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Amina Ali", "S001", "Big Data Analysis"),
            new Student("Timur Asan", "S002", "Computer Science"),
            new Student("Dana Murat", "S003", "Software Engineering"),
            new Student("Ilyas Omar", "S004", "Big Data Analysis"),
            new Student("Mira Akim", "S005", "Cybersecurity")
        };
        double[] gpas = {3.90, 3.50, 3.20, 3.70, 2.95};
        int[] credits = {48, 54, 66, 51, 45};
        Course course = new Course("Object-Oriented Programming", "A. Karim", 6);

        System.out.println("STUDENT RECORDS");
        for (int i = 0; i < students.length; i++) {
            Student student = students[i];
            student.updateGPA(gpas[i]);
            student.addCredits(credits[i]);
            course.addStudent(student, i);
            System.out.println(student);
        }

        System.out.println("\nCOURSE SUMMARY");
        System.out.println(course);
        System.out.printf(Locale.ROOT, "Average GPA: %.2f%n", course.courseAverageGPA());
        Student mostCredits = course.highestCreditStudent();
        System.out.println("Most credits: " + mostCredits.getName() + " (" + mostCredits.getCredits() + ")");

        System.out.println("\nSTUDENT ARRAY ANALYSIS");
        Student top = getTopStudent(students);
        System.out.printf(Locale.ROOT, "Highest GPA: %s (%.2f)%n", top.getName(), top.getGpa());
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        requireArray(arr);
        Student top = null;
        for (Student student : arr) {
            if (student != null && (top == null || student.getGpa() > top.getGpa())) {
                top = student;
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        requireArray(arr);
        int count = 0;
        for (Student student : arr) {
            if (student != null && student.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        requireArray(arr);
        int sum = 0;
        for (Student student : arr) {
            if (student != null) {
                sum = Math.addExact(sum, student.getCredits());
            }
        }
        return sum;
    }

    private static void requireArray(Student[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Student array cannot be null.");
        }
    }
}
