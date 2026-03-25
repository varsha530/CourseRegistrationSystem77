package service;

import dao.CourseDAO;
import model.Course;
import java.sql.SQLException;
import java.util.List;

	public class RegistrationService {
	    private CourseDAO courseDAO;

	    public RegistrationService(CourseDAO courseDAO) {
	        this.courseDAO = courseDAO;
	    }

	    public void registerCourse(Course course) throws SQLException {
	        courseDAO.addCourse(course);
	    }

	    public List<Course> viewCourses() throws SQLException {
	        return courseDAO.getAllCourses();
	    }
	}



