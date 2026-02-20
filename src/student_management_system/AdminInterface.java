package student_management_system;

import java.util.Scanner;

public class AdminInterface {
	
	private static final String INVALID_ID_MESSAGE =
	        "Oops that ID isn't associated to a student yet, press 1 on the main menu to add a student.";
	
	private static int getValidInt(Scanner scanner, String prompt) {
	    int value;

	    while (true) {
	        System.out.print(prompt);
	        if (scanner.hasNextInt()) {
	            value = scanner.nextInt();
	            scanner.nextLine(); 
	            return value;
	        } else {
	            System.out.println("Sorry that input isn't valid, please enter a number.");
	            scanner.nextLine();
	        }
	    }
	}
	
	private static String getValidGrade(Scanner scanner, String prompt) {
	    String grade;

	    while (true) {
	        System.out.print(prompt);
	        grade = scanner.nextLine().trim().toUpperCase();

	        if (grade.matches("[A-F]")) {
	            return grade;
	        } else {
	            System.out.println("Invalid grade. Please enter A, B, C, D, E, or F.");
	        }
	    }
	}


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Student Record Management System ---");
            System.out.println("1. Add New Student");
            System.out.println("2. Update Student Information");
            System.out.println("3. View Student Details");
            System.out.println("4. Display Total Number of Students");
            System.out.println("5. Exit\n");

            choice = getValidInt(scanner, "Enter your choice: ");

            switch (choice) {

            	case 1:
            		int id;

            		while (true) {
            			id = getValidInt(scanner, "Enter Student ID Number: ");

            			if (StudentManagement.getStudentById(id) == null) {
            				break; 
            			}

            			System.out.println("That Student ID already exists. Please enter a different ID.");
            		}

            		System.out.print("Enter name: ");
            		String name = scanner.nextLine();

            		int age = getValidInt(scanner, "Enter Age As A Number: ");

            		String grade = getValidGrade(scanner, "Enter Letter Grade (A-F): ");

            		StudentManagement.addStudent(id, name, age, grade);
            		System.out.println("Student added successfully.");
            		break;


                case 2:
                    int updateId = getValidInt(scanner, "Enter Student ID Number To Update: ");

                    Student existingStudent = StudentManagement.getStudentById(updateId);
                    if (existingStudent == null) {
                        System.out.println(INVALID_ID_MESSAGE);
                        break;
                    }

                    System.out.print("Enter New Name: ");
                    String newName = scanner.nextLine();

                    int newAge = getValidInt(scanner, "Enter New Age As A Number: ");

                    String newGrade = getValidGrade(scanner, "Enter New Letter Grade (A-F): ");

                    StudentManagement.updateStudent(updateId, newName, newAge, newGrade);
                    System.out.println("Student updated successfully.");
                    break;

                case 3:
                    int viewId = getValidInt(scanner, "Enter Student ID to view: ");

                    Student student = StudentManagement.getStudentById(viewId);
                    if (student != null) {
                        student.displayStudent();
                    } else {
                        System.out.println(INVALID_ID_MESSAGE);
                    }
                    break;
               
                case 4:
                    int total = StudentManagement.getTotalStudents();
                    System.out.println("Total students in the system: " + total);
                    break;

                case 5:
                    System.out.println("Exiting Student Management System. Goodbye.");
                    break;

                default:
                    System.out.println("Sorry, that's not a valid option. Please select 1–5.");
            }

        } while (choice != 5);

        scanner.close();
    }
}

