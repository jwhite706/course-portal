/*
 * Name: Joshua White
 * Section: 2
 * FSC Honor Code: "I will practice academic and personal integrity and excellence of character
 * and expect the same from others."
 */

import java.util.*;

// The Student class represents one node of a course's linked list.
// Each Student stores one student's record for one course.
public class Student {
    // These set up all the variables that are needed.
    private String courseNumber;   // course this record belongs to
    private int ID;                // student ID number
    private String firstName;      // student's first name
    private String lastName;       // student's last name
    private int[] examGrades;      // Exam 1, Exam 2, Final Exam
    private double finalGrade;     // weighted final grade
    private char letterGrade;      // letter grade based on final grade
    private static int numStudents; // total Student objects currently in the system
    private Student next;          // reference to the next node in the linked list

    // This is the constructor that will build the different students.
    public Student(String courseNumber, int ID, String firstName, String lastName, int[] examGrades) {
        this.courseNumber = courseNumber;
        this.ID = ID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.examGrades = examGrades;
        // Work out the final grade and letter grade right away
        calculateGrades();
        // A new node starts out not pointing to anything
        this.next = null;
        numStudents++;
    }

    // This is what will be used to calculate the final grade and what letter the final grade correlates to.
    // Exam 1 = 30%, Exam 2 = 30%, Final Exam = 40%.
    private void calculateGrades() {
        if (examGrades != null && examGrades.length == 3) {
            finalGrade = examGrades[0] * 0.3 + examGrades[1] * 0.3 + examGrades[2] * 0.4;

            // Standard 10-point grading scale
            if (finalGrade >= 90) letterGrade = 'A';
            else if (finalGrade >= 80) letterGrade = 'B';
            else if (finalGrade >= 70) letterGrade = 'C';
            else if (finalGrade >= 60) letterGrade = 'D';
            else letterGrade = 'F';
        }
    }

    // Returns one exam score (0 = Exam 1, 1 = Exam 2, 2 = Final Exam).
    // Returns 0 if the index is not valid.
    public int getExamScore(int index) {
        if (examGrades != null && index >= 0 && index < examGrades.length) {
            return examGrades[index];
        }
        return 0;
    }

    // These are the pairs of getters and setters that will get the information that is needed and then will set it.
    public String getCourseNumber() { return courseNumber; }
    public void setCourseNumber(String courseNumber) { this.courseNumber = courseNumber; }

    public int getID() { return ID; }
    public void setID(int ID) { this.ID = ID; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    // Changing the exam grades means the final/letter grade must be recalculated
    public int[] getExamGrades() { return examGrades; }
    public void setExamGrades(int[] examGrades) {
        this.examGrades = examGrades;
        calculateGrades();
    }

    // Grades are calculated automatically, so only getters are needed
    public double getFinalGrade() { return finalGrade; }
    public char getLetterGrade() { return letterGrade; }

    // Link to the next node in the list
    public Student getNext() { return next; }
    public void setNext(Student next) { this.next = next; }

    // Total count of students across all courses
    public static int getNumStudents() { return numStudents; }

    // Called whenever a student node is removed from a list
    public static void decrementNumStudents() {
        if (numStudents > 0) {
            numStudents--;
        }
    }
}
