# Student Management System

**Assignment 1 · Object-Oriented Programming**

## Project overview

This Java console program enrolls five fictional students in a course and prints their academic records. It answers two different questions about the group. Who has the highest GPA, and who has earned the most credits? In this example Amina Ali leads with a GPA of **3.90**, while Dana Murat leads with **66 credits**.

The program uses constructors to create records, private fields to protect them, and loops to process arrays of objects. It runs with fixed sample data so that each result can be checked by hand.

## Compile and run

Use a Java Development Kit (JDK) with `javac` and `java` available in your terminal. The project was tested with OpenJDK 21 and uses only the Java standard library.

From the repository root, run

```sh
cd src
javac *.java
java Main
```

The program prints the records and both summaries, then exits. To try another data set, edit the student records, GPA values and credits in [Main.java](src/Main.java). Keep those arrays the same length and recompile.

## Class design

### [Student](src/Student.java)

Each object holds five private fields. The constructor accepts `name`, `id` and `major` and initializes `gpa` to `0.0` and `credits` to `0`.

| Field | Type | Access and validation |
| --- | --- | --- |
| `name` | `String` | `getName()` and `setName()` read and update the full name. |
| `id` | `String` | `getId()` and `setId()` preserve letters and leading zeros. |
| `major` | `String` | `getMajor()` and `setMajor()` manage the academic program. |
| `gpa` | `double` | `getGpa()` and `setGpa()` use a 0.0–4.0 scale. The setter rejects nonfinite values. |
| `credits` | `int` | `getCredits()` and `setCredits()` manage a nonnegative total. |

All three text setters trim spaces and reject null or blank input. `updateGPA()` calls `setGpa()` so both entry points enforce the same rule. `addCredits()` increases the current total and rejects negative increments. `isHonors()` returns true for a GPA of 3.5 or higher. Printing a student calls `toString()`, which shows the record and adds an honors label when appropriate.

### [Course](src/Course.java)

The constructor takes a course name, an instructor and a positive capacity. It stores `courseName` and `instructor` and creates a private `Student[] students` array. This is composition at the roster level. Each course owns its array, while the array holds references to the student objects created in `Main`. Updating a student's credits therefore changes the next course calculation without copying any records.

- `addStudent(s, index)` fills a zero-based slot. It rejects a null student, an invalid index or an occupied seat.
- `courseAverageGPA()` adds the GPAs of enrolled students and divides by the number of occupied seats. An empty course returns `0.0`.
- `highestCreditStudent()` keeps the student with the largest credit total. It returns `null` for an empty course.
- `toString()` displays the course name, instructor, enrollment and capacity.

### [Main](src/Main.java)

The driver constructs the students, updates their GPAs and credits, and adds each student to the course. It also analyzes the original array using three static methods.

| Method | How it processes the array |
| --- | --- |
| `getTopStudent(Student[] arr)` | Retains the student with the highest GPA, or returns `null` if there are no records. |
| `countHonors(Student[] arr)` | Increments a counter whenever `isHonors()` returns true. |
| `totalCredits(Student[] arr)` | Adds each student's credits with an overflow check. |

All three methods reject a null array and skip empty slots. Both searches for a maximum keep the first student in a tie. Each calculation visits the array once, taking **O(n) time** and **O(1) extra space** for an array of length *n*.

## Program output and analysis

![Console run showing five student records, a course with one open seat, and the array results](docs/screenshots/program.png)

| Measure | Result | Calculation |
| --- | --- | --- |
| Course average GPA | **3.45** | (3.90 + 3.50 + 3.20 + 3.70 + 2.95) / 5 |
| Highest GPA | **Amina Ali** | 3.90 is the largest of the five GPAs. |
| Most credits | **Dana Murat** | 66 is the largest credit total. |
| Honors students | **3 of 5** | Amina, Timur and Ilyas meet the 3.50 cutoff. |
| Total credits | **264** | 48 + 54 + 66 + 51 + 45 |

The sixth seat is deliberately empty. Dividing the GPA sum of 17.25 by the full capacity would give 2.875. Only five students are enrolled, so the correct mean is 3.45. Each enrolled student contributes one GPA, regardless of credit total.

Timur's GPA is exactly 3.50. A strict greater-than comparison would leave him out and report only two honors students. This makes the sample useful for checking the inclusive threshold.

## Verification

From the repository root, compile the source and the [test program](tests/StudentManagementTest.java) into a separate output folder. If you are still in `src`, run `cd ..` first.

```sh
javac -d out src/*.java tests/*.java
java -cp out StudentManagementTest
```

![Console run confirming that all 39 checks passed](docs/screenshots/tests.png)

The checks cover initial values, invalid updates, GPA boundaries, empty and partially filled arrays, ties, invalid enrollment indices and credit overflow. One test enrolls two students with GPAs of 4.0 and 0.0 in a three-seat course. The expected average is 2.0 because a student with a zero GPA still counts.

## Reflection

The most useful distinction I learned was the difference between an empty array slot and a student whose GPA starts at zero. Both contribute zero to the sum, but only one belongs in the student count. Keeping a separate enrollment counter made the calculation easier to follow. The three-seat test helped me check that distinction directly.

Encapsulation also simplified the driver. At first, checking the GPA in the counting loop seemed straightforward. Putting the rule in `isHonors()` lets the printed label and the count use the same decision. If the cutoff changes, I can update one method and rerun the boundary tests to check both results.
