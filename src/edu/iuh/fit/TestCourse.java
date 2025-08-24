package edu.iuh.fit;
import java.util.Scanner;
public class TestCourse {

	
	    private static Scanner sc = new Scanner(System.in);
	    private static CourseList courseList = new CourseList();

	    public static void main(String[] args) {
	        initData();

	        int choice;
	        do {
	            showMenu();
	            choice = sc.nextInt();
	            sc.nextLine();
	            switch (choice) {
	                case 1 -> addCourse();
	                case 2 -> courseList.listCourses();
	                case 3 -> removeCourse();
	                case 4 -> searchById();
	                case 5 -> searchByTitle();
	                case 6 -> searchByDepartment();
	                case 7 -> searchByCredit();
	                case 8 -> showMaxCreditCourses();
	                case 9 -> {
	                    courseList.sortByTitle();
	                    courseList.listCourses();
	                }
	                case 0 -> System.out.println("Bye!");
	                default -> System.out.println("Invalid choice!");
	            }
	        } while (choice != 0);
	    }

	    private static void initData() {
	        courseList.addCourse(new Course("C101", "Java Programming", 3, "IT"));
	        courseList.addCourse(new Course("C102", "Database Systems", 4, "IT"));
	        courseList.addCourse(new Course("C103", "Physics", 2, "Science"));
	    }

	    private static void showMenu() {
	        System.out.println("\n--- COURSE MENU ---");
	        System.out.println("1. Add course");
	        System.out.println("2. List all courses");
	        System.out.println("3. Remove course by ID");
	        System.out.println("4. Search course by ID");
	        System.out.println("5. Search course by Title");
	        System.out.println("6. Search course by Department");
	        System.out.println("7. Search course by Credit");
	        System.out.println("8. Find courses with max credit");
	        System.out.println("9. Sort by Title");
	        System.out.println("0. Exit");
	        System.out.print("Your choice: ");
	    }

	    private static void addCourse() {
	        try {
	            System.out.print("ID: ");
	            String id = sc.nextLine();
	            System.out.print("Title: ");
	            String title = sc.nextLine();
	            System.out.print("Credit: ");
	            int credit = sc.nextInt();
	            sc.nextLine();
	            System.out.print("Department: ");
	            String dept = sc.nextLine();

	            Course c = new Course(id, title, credit, dept);
	            courseList.addCourse(c);
	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	    }

	    private static void removeCourse() {
	        System.out.print("Enter course ID: ");
	        String id = sc.nextLine();
	        courseList.removeCourse(id);
	    }

	    private static void searchById() {
	        System.out.print("Enter ID: ");
	        String id = sc.nextLine();
	        Course c = courseList.searchCourse(id);
	        System.out.println(c != null ? c : "Not found!");
	    }

	    private static void searchByTitle() {
	        System.out.print("Enter title: ");
	        String title = sc.nextLine();
	        courseList.searchByTitle(title).forEach(System.out::println);
	    }

	    private static void searchByDepartment() {
	        System.out.print("Enter department: ");
	        String dept = sc.nextLine();
	        courseList.searchByDepartment(dept).forEach(System.out::println);
	    }

	    private static void searchByCredit() {
	        System.out.print("Enter credit: ");
	        int credit = sc.nextInt();
	        courseList.searchByCredit(credit).forEach(System.out::println);
	    }

	    private static void showMaxCreditCourses() {
	        courseList.findMaxCreditCourses().forEach(System.out::println);
	    }
	}
