import java.sql.*;

public class StudentDAO {
    Connection conn = DBConnection.getConnection();

    public StudentDAO() {
        try {
            String create = "CREATE TABLE IF NOT EXISTS students (" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                            "name TEXT," +
                            "age INTEGER," +
                            "dept TEXT)";
            conn.createStatement().execute(create);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addStudent(Student s) {
        String query = "INSERT INTO students(name, age, dept) VALUES(?, ?, ?)";
        try {
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getDept());
            ps.executeUpdate();
            System.out.println("Student Added Successfully!");
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void viewStudents() {
        String query = "SELECT * FROM students";
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(query);
            System.out.println("\n--- Student List ---");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getInt("age") + " | " +
                    rs.getString("dept")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void updateStudent(int id, String name, int age, String dept) {
        String query = "UPDATE students SET name=?, age=?, dept=? WHERE id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, dept);
            ps.setInt(4, id);
            ps.executeUpdate();
            System.out.println("Student Updated Successfully!");
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void deleteStudent(int id) {
        String query = "DELETE FROM students WHERE id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Student Deleted Successfully!");
        } catch (Exception e) { e.printStackTrace(); }
    }
}