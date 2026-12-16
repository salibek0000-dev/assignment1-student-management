public class Course {
    private final String courseName;
    private final String instructor;
    private final Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be blank.");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor cannot be blank.");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Course capacity must be positive.");
        }
        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        students = new Student[size];
    }

    public void addStudent(Student s, int index) {
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException("Invalid course index: " + index);
        }
        if (s == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (students[index] != null) {
            throw new IllegalStateException("Course slot " + index + " is occupied.");
        }
        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int enrolled = 0;
        // Empty seats must not lower the average.
        for (Student student : students) {
            if (student != null) {
                sum += student.getGpa();
                enrolled++;
            }
        }
        return enrolled == 0 ? 0.0 : sum / enrolled;
    }

    public Student highestCreditStudent() {
        Student leader = null;
        for (Student student : students) {
            if (student != null && (leader == null || student.getCredits() > leader.getCredits())) {
                leader = student;
            }
        }
        return leader;
    }

    @Override
    public String toString() {
        int enrolled = 0;
        for (Student student : students) {
            if (student != null) {
                enrolled++;
            }
        }
        return courseName + " | Instructor: " + instructor
                + " | Enrolled: " + enrolled + "/" + students.length;
    }
}
