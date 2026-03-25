package dao;
	
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Course;

	public class CourseDAO {
	    private Connection conn;

	    public CourseDAO(Connection conn) {
	        this.conn = conn;
	    }

	    public void addCourse(Course course) throws SQLException {
	        String sql = "INSERT INTO courses (id, name, instructor) VALUES (?, ?, ?)";
	        PreparedStatement stmt = conn.prepareStatement(sql);
	        stmt.setInt(1, course.getId());
	        stmt.setString(2, course.getName());
	        stmt.setString(3, course.getInstructor());
	        stmt.executeUpdate();
	    }

	    public List<Course> getAllCourses() throws SQLException {
	        List<Course> courses = new ArrayList<>();
	        String sql = "SELECT * FROM courses";
	        Statement stmt = conn.createStatement();
	        ResultSet rs = stmt.executeQuery(sql);

	        while (rs.next()) {
	            courses.add(new Course(rs.getInt("id"), rs.getString("name"), rs.getString("instructor")));
	        }
	        return courses;
	    }
	}

		



