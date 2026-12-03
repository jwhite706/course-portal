/*
 * Name: Joshua White
 * Section: 2
 * FSC Honor Code: "I will practice academic and personal integrity and excellence of character
 * and expect the same from others."
 */

import java.util.*;

// Main program for the FSC Grade Book.
// Reads the list of courses, then reads and runs commands until QUIT.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Scanner for user input

        System.out.println("Welcome to the FSC Grade Book.\n");

        // Read the number of courses first
        int numCourses = Integer.parseInt(input.nextLine().trim());

        // Create array to hold course rosters (one linked list per course)
        FSCcourseRoster[] courses = new FSCcourseRoster[numCourses];

        System.out.println("The following course(s) have been added to the database:");

        // Loop through number of courses, create each linked list, and store its course number
        for (int i = 0; i < numCourses; i++) {
            courses[i] = new FSCcourseRoster();
            String courseNumber = input.nextLine().trim();
            courses[i].setCourseNumber(courseNumber);
            System.out.println("\t" + courseNumber); // print each course as it is read
        }
        System.out.println(); // blank line after the course list

        // Main command loop, runs until QUIT is read (or input ends)
        boolean running = true;
        while (running && input.hasNextLine()) {
            String line = input.nextLine().trim();
            // Skip any empty lines in the input
            if (line.isEmpty()) {
                continue;
            }
            // Split the line into the command and its arguments
            String[] parts = line.split("\\s+");
            String command = parts[0].toUpperCase();

            switch (command) {

                case "ADDRECORD":
                    addRecord(parts, courses);
                    break;

                case "DELETERECORD":
                    deleteRecord(parts, courses);
                    break;

                case "SEARCHBYID":
                    searchByID(parts, courses);
                    break;

                case "SEARCHBYNAME":
                    searchByName(parts, courses);
                    break;

                case "DISPLAYSTATS":
                    displayStats(parts, courses);
                    break;

                case "DISPLAYSTUDENTS":
                    displayStudents(parts, courses);
                    break;

                case "QUIT":
                    // The sample output really does say "the the"
                    System.out.println("Thank you for using the the FSC Grade Book.\n");
                    System.out.println("Goodbye.");
                    running = false;
                    break;

                default:
                    // Input is guaranteed valid, but handle it just in case
                    System.out.println("Unknown command.\n");
                    break;
            }
        }

        input.close(); // close scanner at end
    }

    // ADDRECORD courseNum ID first last exam1 exam2 exam3
    // Makes a new Student and inserts it into the matching course's linked list.
    private static void addRecord(String[] parts, FSCcourseRoster[] courses) {
        System.out.println("Command: ADDRECORD");

        // Pull out all student info from the input line
        String courseNum = parts[1];
        int studentID = Integer.parseInt(parts[2]);
        String firstName = parts[3];
        String lastName = parts[4];
        int[] exams = new int[3];
        exams[0] = Integer.parseInt(parts[5]);
        exams[1] = Integer.parseInt(parts[6]);
        exams[2] = Integer.parseInt(parts[7]);

        // Look for the matching course to add the student
        for (FSCcourseRoster course : courses) {
            if (course.getCourseNumber().equals(courseNum)) {
                // Only create the Student once we know the course exists
                Student s = new Student(courseNum, studentID, firstName, lastName, exams);
                course.insert(s); // add student to the course's linked list
                System.out.printf("\t%s %s (ID# %d) has been added to %s.%n",
                        firstName, lastName, studentID, courseNum);
                System.out.printf("\tFinal Grade: %.2f (%c).%n%n",
                        s.getFinalGrade(), s.getLetterGrade());
                return;
            }
        }

        // No matching course was found
        System.out.println("\tERROR: cannot add student. Course \"" + courseNum + "\" does not exist.\n");
    }

    // DELETERECORD ID
    // Removes the student from EVERY course they are registered in.
    private static void deleteRecord(String[] parts, FSCcourseRoster[] courses) {
        System.out.println("Command: DELETERECORD");
        // The student ID to remove
        int id = Integer.parseInt(parts[1]);
        // Tracks whether we removed the student from at least one course
        boolean deleted = false;

        // Go through each course to see if the student exists
        for (FSCcourseRoster course : courses) {
            // Grab the node first so we still have the name after deleting it
            Student s = course.searchByID(id);
            if (s != null && course.delete(id)) {
                System.out.printf("\t%s %s (ID# %d) has been deleted from %s.%n",
                        s.getFirstName(), s.getLastName(), s.getID(), course.getCourseNumber());
                deleted = true;
            }
        }

        // The ID was not in any course
        if (!deleted) {
            System.out.printf("\tERROR: cannot delete student. ID# %d does not exist.%n", id);
        }
        System.out.println();
    }

    // Prints one student's record for one course (used by both search commands)
    private static void printRecord(Student s, FSCcourseRoster course) {
        System.out.printf("Student Record for %s %s (ID# %d):%n",
                s.getFirstName(), s.getLastName(), s.getID());
        System.out.printf("\tCourse: %s%n", course.getCourseNumber());
        System.out.printf("\t\tExam 1:       %d%n", s.getExamScore(0));
        System.out.printf("\t\tExam 2:       %d%n", s.getExamScore(1));
        System.out.printf("\t\tFinal Exam:   %d%n", s.getExamScore(2));
        System.out.printf("\t\tFinal Grade:  %.2f%n", s.getFinalGrade());
        System.out.printf("\t\tLetter Grade: %c%n", s.getLetterGrade());
    }

    // SEARCHBYID ID
    // Prints the student's record from every course they are in.
    private static void searchByID(String[] parts, FSCcourseRoster[] courses) {
        System.out.println("Command: SEARCHBYID");
        // The student ID to look for
        int id = Integer.parseInt(parts[1]);
        // Tracks whether the student was found in any course
        boolean found = false;

        // Check all courses for this student ID
        for (FSCcourseRoster course : courses) {
            Student s = course.searchByID(id);
            if (s != null) {
                printRecord(s, course);
                found = true;
            }
        }

        if (!found) {
            System.out.printf("\tERROR: there is no record for student ID# %d.%n", id);
        }
        System.out.println();
    }

    // SEARCHBYNAME first last
    // Prints the student's record from every course they are in.
    private static void searchByName(String[] parts, FSCcourseRoster[] courses) {
        System.out.println("Command: SEARCHBYNAME");
        // The name to look for
        String firstName = parts[1];
        String lastName = parts[2];
        // Tracks whether the student was found in any course
        boolean found = false;

        // Check all courses for this student by name
        for (FSCcourseRoster course : courses) {
            Student s = course.searchByName(firstName, lastName);
            if (s != null) {
                printRecord(s, course);
                found = true;
            }
        }

        if (!found) {
            System.out.printf("\tERROR: there is no record for student \"%s %s\".%n", firstName, lastName);
        }
        System.out.println();
    }

    // DISPLAYSTATS courseNum | ALL
    // Uses the same stats layout for one course or for all courses.
    private static void displayStats(String[] parts, FSCcourseRoster[] courses) {
        String target = parts[1];
        boolean all = target.equals("ALL");
        System.out.println("Command: DISPLAYSTATS (" + target + ")");

        // Running totals for the stats
        int total = 0;
        double sum = 0;
        double highest = 0;
        double lowest = Double.MAX_VALUE;
        int[] letterCounts = new int[5]; // A, B, C, D, F
        String letters = "ABCDF";

        // Walk every linked list we care about and add up the stats
        for (FSCcourseRoster course : courses) {
            if (!all && !course.getCourseNumber().equals(target)) {
                continue; // skip courses that were not asked for
            }
            for (Student s = course.getHead(); s != null; s = s.getNext()) {
                double grade = s.getFinalGrade();
                total++;
                sum += grade;
                highest = Math.max(highest, grade);
                lowest = Math.min(lowest, grade);
                letterCounts[letters.indexOf(s.getLetterGrade())]++;
            }
        }

        // With no students, everything prints as 0
        if (total == 0) {
            lowest = 0;
        }
        double average = total > 0 ? sum / total : 0;

        // Header is different for ALL vs a single course
        if (all) {
            System.out.println("Statistical Results for All Courses:");
        } else {
            System.out.println("Statistical Results of " + target + ":");
        }
        System.out.printf("\tTotal number of student records: %d%n", total);
        System.out.printf("\tAverage Score: %.2f%n", average);
        System.out.printf("\tHighest Score: %.2f%n", highest);
        System.out.printf("\tLowest Score:  %.2f%n", lowest);

        // One line per letter grade with its percentage of the class
        for (int i = 0; i < 5; i++) {
            double pct = total > 0 ? 100.0 * letterCounts[i] / total : 0;
            System.out.printf("\tTotal '%c' Grades: %d (%.2f%% of class)%n", letters.charAt(i), letterCounts[i], pct);
        }
        System.out.println();
    }

    // DISPLAYSTUDENTS courseNum | ALL
    // Prints the roster(s). For ALL, empty courses are skipped.
    private static void displayStudents(String[] parts, FSCcourseRoster[] courses) {
        String target = parts[1];
        System.out.println("Command: DISPLAYSTUDENTS (" + target + ")");

        if (target.equals("ALL")) {
            boolean anyStudents = false;
            // Print every course that has at least one student
            for (FSCcourseRoster course : courses) {
                if (!course.isEmpty()) {
                    course.printRoster();
                    anyStudents = true;
                }
            }
            if (!anyStudents) {
                System.out.println("\tERROR: there are no students currently in the system.");
            }
        } else {
            // Print just the requested course (guaranteed to exist)
            for (FSCcourseRoster course : courses) {
                if (course.getCourseNumber().equals(target)) {
                    if (course.isEmpty()) {
                        System.out.println("\tERROR: there are no student records for " + target + ".");
                    } else {
                        course.printRoster();
                    }
                    break;
                }
            }
        }
        System.out.println();
    }
}
