public class StudentManagementTest {
    private static int checks;

    public static void main(String[] args) {
        testStudent();
        System.out.println("PASS  Student defaults, updates, honors and validation");
        testCourse();
        System.out.println("PASS  Course enrollment, empty seats, ties and invalid indices");
        testArrays();
        System.out.println("PASS  Array leaders, counts, totals and empty input");
        System.out.println("All " + checks + " checks passed.");
    }

    private static void testStudent() {
        Student s = new Student("  Amina Ali  ", "001", "Computing");
        check(s.getName().equals("Amina Ali") && s.getId().equals("001"), "name and ID");
        check(s.getGpa() == 0.0 && s.getCredits() == 0, "initial values");
        s.setName("Dana");
        s.setId("002");
        s.setMajor("Data Science");
        check(s.getName().equals("Dana") && s.getId().equals("002")
                && s.getMajor().equals("Data Science"), "updated fields");
        s.setGpa(3.49);
        check(!s.isHonors(), "below threshold");
        s.updateGPA(3.5);
        check(s.isHonors(), "inclusive honors threshold");
        s.setCredits(5);
        s.addCredits(3);
        check(s.getCredits() == 8, "accumulated credits");
        check(s.toString().contains("3.50") && s.toString().contains("Dana"), "student text");
        expect(IllegalArgumentException.class, () -> s.setName("  "));
        expect(IllegalArgumentException.class, () -> s.setId(null));
        expect(IllegalArgumentException.class, () -> s.setMajor(""));
        expect(IllegalArgumentException.class, () -> s.updateGPA(4.1));
        expect(IllegalArgumentException.class, () -> s.setGpa(-0.1));
        expect(IllegalArgumentException.class, () -> s.setGpa(Double.NaN));
        expect(IllegalArgumentException.class, () -> s.addCredits(-1));
        expect(IllegalArgumentException.class, () -> s.setCredits(-1));
        check(s.getGpa() == 3.5 && s.getCredits() == 8, "failed updates preserve state");
        expect(ArithmeticException.class, () -> s.addCredits(Integer.MAX_VALUE));
    }

    private static void testCourse() {
        Course course = new Course("Java", "A. Karim", 3);
        check(course.courseAverageGPA() == 0.0, "empty average");
        check(course.highestCreditStudent() == null, "empty leader");
        Student a = new Student("A", "1", "CS");
        Student b = new Student("B", "2", "CS");
        a.setGpa(4.0);
        course.addStudent(b, 2);
        course.addStudent(a, 1);
        check(course.courseAverageGPA() == 2.0, "include a zero GPA and skip a vacant seat");
        check(course.highestCreditStudent() == a, "first occupied slot wins ties");
        b.addCredits(15);
        b.setGpa(3.0);
        check(course.highestCreditStudent() == b, "updated credit leader");
        check(course.courseAverageGPA() == 3.5, "shared student changes");
        check(course.toString().contains("2/3"), "enrollment summary");
        expect(IndexOutOfBoundsException.class, () -> course.addStudent(a, -1));
        expect(IndexOutOfBoundsException.class, () -> course.addStudent(a, 3));
        expect(IllegalStateException.class, () -> course.addStudent(b, 1));
        expect(IllegalArgumentException.class, () -> course.addStudent(null, 0));
        expect(IllegalArgumentException.class, () -> new Course("Java", "A", 0));
        expect(IllegalArgumentException.class, () -> new Course("", "A", 2));
        expect(IllegalArgumentException.class, () -> new Course("Java", null, 2));
    }

    private static void testArrays() {
        Student a = new Student("A", "1", "CS");
        Student b = new Student("B", "2", "CS");
        Student[] group = {null, a, null, b};
        a.setGpa(3.25);
        b.setGpa(3.5);
        a.addCredits(12);
        b.addCredits(9);
        check(Main.getTopStudent(group) == b, "later GPA leader");
        check(Main.countHonors(group) == 1, "honors count");
        check(Main.totalCredits(group) == 21, "credit sum");
        a.setGpa(3.5);
        check(Main.getTopStudent(group) == a, "first GPA tie");
        Student[] empty = {};
        check(Main.getTopStudent(empty) == null, "empty array leader");
        check(Main.countHonors(empty) == 0 && Main.totalCredits(empty) == 0, "empty totals");
        expect(IllegalArgumentException.class, () -> Main.getTopStudent(null));
        b.setCredits(Integer.MAX_VALUE);
        expect(ArithmeticException.class, () -> Main.totalCredits(group));
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
        checks++;
    }

    private static void expect(Class<? extends RuntimeException> type, Runnable operation) {
        try {
            operation.run();
        } catch (RuntimeException error) {
            if (!type.isInstance(error)) {
                throw error;
            }
            checks++;
            return;
        }
        throw new AssertionError("Expected " + type.getSimpleName());
    }
}
