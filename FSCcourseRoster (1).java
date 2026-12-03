/*
 * Name: Joshua White
 * Section: 2
 * FSC Honor Code: "I will practice academic and personal integrity and excellence of character
 * and expect the same from others."
 */

import java.util.*;

// FSCcourseRoster is the linked list class. Each object is one course,
// and it holds a linked list of Student nodes kept in order by student ID.
public class FSCcourseRoster {
    // These set up all the variables that are needed.
    private Student head;          // first node of the linked list
    private String courseNumber;   // course this roster represents

    // Constructor: starts with an empty list and no course number
    public FSCcourseRoster() {
        head = null;
        courseNumber = "";
    }

    // Returns true if there are no students in this course
    public boolean isEmpty() { return head == null; }

    // Getter and setter for the course number
    public void setCourseNumber(String courseNumber) { this.courseNumber = courseNumber; }
    public String getCourseNumber() { return courseNumber; }

    // Returns the first node so Main can walk the list for stats
    public Student getHead() { return head; }

    // Adds a student to this course, keeping the list sorted by ID (smallest first).
    public void insert(Student student) {
        if (student == null) {
            return;
        }

        // Case 1: list is empty, or the new student belongs before the current head
        if (head == null || student.getID() < head.getID()) {
            // Makes the new student point to the old head
            student.setNext(head);
            // Makes the head the new student
            head = student;
            return;
        }

        // Case 2: walk the list until the next node has a larger ID
        Student current = head;
        while (current.getNext() != null && current.getNext().getID() < student.getID()) {
            current = current.getNext();
        }

        // Link the new student in between current and current.next
        student.setNext(current.getNext());
        current.setNext(student);
    }

    // This will remove a student from a course by using their student id.
    // Returns true if the student was found and removed.
    public boolean delete(int ID) {
        Student current = head;
        Student previous = null;

        // Looks through the linked list to find the student
        while (current != null) {
            if (current.getID() == ID) {
                // If the student we are looking for is the current head
                if (previous == null) {
                    head = current.getNext();
                } else {
                    // Skips over the node being deleted
                    previous.setNext(current.getNext());
                }
                // Decreases the student count.
                Student.decrementNumStudents();
                return true;
            }
            // Changes to the next node.
            previous = current;
            current = current.getNext();
        }
        // returns false if the ID was never found.
        return false;
    }

    // Finds a student by ID. Returns the node, or null if not found.
    public Student searchByID(int ID) {
        Student current = head;
        // Looks through the linked list
        while (current != null) {
            if (current.getID() == ID) {
                // This means the student was found
                return current;
            }
            current = current.getNext();
        }
        // Null is returned if the student is not found.
        return null;
    }

    // Finds a student by first and last name. Returns the node, or null if not found.
    public Student searchByName(String firstName, String lastName) {
        Student current = head;

        // Looks through the linked list
        while (current != null) {
            if (current.getFirstName().equalsIgnoreCase(firstName) &&
                current.getLastName().equalsIgnoreCase(lastName)) {
                // This means the student was found
                return current;
            }
            current = current.getNext();
        }
        // Student was not found
        return null;
    }

    // Prints one student's full record (used by DISPLAYSTUDENTS)
    private void printStudent(Student s) {
        System.out.printf("\t%s %s (ID# %d):%n", s.getFirstName(), s.getLastName(), s.getID());
        System.out.printf("\t\tExam 1:       %d%n", s.getExamScore(0));
        System.out.printf("\t\tExam 2:       %d%n", s.getExamScore(1));
        System.out.printf("\t\tFinal Exam:   %d%n", s.getExamScore(2));
        System.out.printf("\t\tFinal Grade:  %.2f%n", s.getFinalGrade());
        System.out.printf("\t\tLetter Grade: %c%n", s.getLetterGrade());
    }

    // Prints the whole roster for this course. Main checks for an empty list first.
    public void printRoster() {
        System.out.println("Course Roster for " + courseNumber + ":");
        Student current = head;

        // This moves through the linked list printing everything out.
        while (current != null) {
            printStudent(current);
            current = current.getNext();
        }
    }
}
