package main;

import dao.CourseDAO;
import service.RegistrationService;
import model.Course;
import java.sql.*;

public class CourseRegistrationApp {
     public static void main(String[] args) {
		       try {
		            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/course_db", "root", "priya1905");
		            CourseDAO courseDAO = new CourseDAO(conn);
		            RegistrationService service = new RegistrationService(courseDAO);

		            // Register a new course
		            service.registerCourse(new Course(1, "Java Programming", "Dr. Smith"));
		            service.registerCourse(new Course(2, "Database Systems", "Prof. Johnson"));

		            // View all courses
		            for (Course c : service.viewCourses()) {
		                System.out.println(c);
		            }

		            conn.close();
		        } catch (SQLException e) {
		            e.printStackTrace();
		        }
		    }
		


	}


