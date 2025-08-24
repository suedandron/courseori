package edu.iuh.fit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;


	public class CourseList {
	    private ArrayList<Course> courses;

	    public CourseList() {
	        courses = new ArrayList<>();
	    }

	    public boolean addCourse(Course c) {
	        if (exists(c)) {
	            System.out.println("Course already exists!");
	            return false;
	        }
	        return courses.add(c);
	    }

	    public boolean exists(Course c) {
	        return courses.stream().anyMatch(course -> course.getId().equalsIgnoreCase(c.getId()));
	    }

	    public void listCourses() {
	        courses.forEach(System.out::println);
	    }

	    public boolean removeCourse(String id) {
	        Course c = searchCourse(id);
	        if (c == null) {
	            System.out.println("Course not found!");
	            return false;
	        }
	        return courses.remove(c);
	    }

	    public Course searchCourse(String id) {
	        return courses.stream()
	                      .filter(c -> c.getId().equalsIgnoreCase(id))
	                      .findFirst()
	                      .orElse(null);
	    }

	    public ArrayList<Course> searchByTitle(String title) {
	        ArrayList<Course> result = new ArrayList<>();
	        for (Course c : courses) {
	            if (c.getTitle().toLowerCase().contains(title.toLowerCase())) {
	                result.add(c);
	            }
	        }
	        return result;
	    }

	    public ArrayList<Course> searchByDepartment(String dept) {
	        ArrayList<Course> result = new ArrayList<>();
	        for (Course c : courses) {
	            if (c.getDepartment().equalsIgnoreCase(dept)) {
	                result.add(c);
	            }
	        }
	        return result;
	    }

	    public ArrayList<Course> searchByCredit(int credit) {
	        ArrayList<Course> result = new ArrayList<>();
	        for (Course c : courses) {
	            if (c.getCredit() == credit) {
	                result.add(c);
	            }
	        }
	        return result;
	    }

	    public ArrayList<Course> findMaxCreditCourses() {
	        int max = courses.stream()
	                         .mapToInt(Course::getCredit)
	                         .max()
	                         .orElse(0);
	        ArrayList<Course> result = new ArrayList<>();
	        for (Course c : courses) {
	            if (c.getCredit() == max) {
	                result.add(c);
	            }
	        }
	        return result;
	    }

	    public void sortByTitle() {
	        Collections.sort(courses, Comparator.comparing(Course::getTitle));
	    }

	    public int size() {
	        return courses.size();
	    }
	}



