import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDA0 {

        public void addStudent(Student s) {
        String query = "INSERT INTO Students VALUES (?, ?, ?, ?)";
        try (Connection con = DBconnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, s.getRollNo());
            pst.setString(2, s.getName());
            pst.setString(3, s.getCourse());
            pst.setDouble(4, s.getMarks());
            pst.executeUpdate();

            System.out.println("✅ Student added successfully!");

        } catch (Exception e) {
            System.out.println("❌ Error adding student: " + e.getMessage());
        }
    }

    public void getStudents(){
        String query = "Select * from Students";
        try( Connection con = DBconnection.getConnection();
        PreparedStatement pst = con.prepareStatement(query)){
            ResultSet rs = pst.executeQuery();
             boolean found = false;
        while (rs.next()) {
            found = true;

            int rollNo = rs.getInt("roll_no");
            String name = rs.getString("name");
            String course = rs.getString("course");
            double marks = rs.getDouble("marks");

            System.out.println("Roll No: " + rollNo + 
                               ", Name: " + name + 
                               ", Course: " + course + 
                               ", Marks: " + marks);
        }

        if (!found) {
            System.out.println("No students found in the database.");
        }


        }
        catch(Exception e){
            System.out.println("Error in getting the student list:" + e.getMessage() );
        }

    }
    public void   getStudentByRollNo(int rollNo){
        String query = "Select * from Students where roll_no = ?";
        try(   Connection con = DBconnection.getConnection();
          PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, rollNo);
        
        // 🔹 Execute query
        ResultSet rs = pst.executeQuery();
        
        // 🔹 Check if record exists
        if (rs.next()) {
            int roll_No = rs.getInt("roll_no");
            String name = rs.getString("name");
            String course = rs.getString("course");
            double marks = rs.getDouble("marks");

            System.out.println("Roll No: " + roll_No + 
                               ", Name: " + name + 
                               ", Course: " + course + 
                               ", Marks: " + marks);
        } else {
            System.out.println("No student found with Roll No: " + rollNo);
        }
            
        } catch (Exception e) {
          System.out.println("Error in getting data:" + e.getMessage());
        }
    }

    public void updateStudent(Student s) {
    String query = "UPDATE Students SET name = ?, course = ?, marks = ? WHERE roll_no = ?";
    
    try (Connection con = DBconnection.getConnection();
         PreparedStatement pst = con.prepareStatement(query)) {
        
        // 🔹 Set the new values
        pst.setString(1, s.getName());
        pst.setString(2, s.getCourse());
        pst.setDouble(3, s.getMarks());
        pst.setInt(4, s.getRollNo());

        int rowsAffected = pst.executeUpdate();
        
        if (rowsAffected > 0) {
            System.out.println("✅ Student record updated successfully!");
        } else {
            System.out.println("⚠️ No student found with Roll No: " + s.getRollNo());
        }

    } catch (Exception e) {
        System.out.println("❌ Error updating student: " + e.getMessage());
    }
}
public void deleteStudent(int rollNo) {
    String query = "DELETE FROM Students WHERE roll_no = ?";
    
    try (Connection con = DBconnection.getConnection();
         PreparedStatement pst = con.prepareStatement(query)) {
        
        // 🔹 Set roll number for deletion
        pst.setInt(1, rollNo);

        int rowsAffected = pst.executeUpdate();
        
        if (rowsAffected > 0) {
            System.out.println("✅ Student deleted successfully!");
        } else {
            System.out.println("⚠️ No student found with Roll No: " + rollNo);
        }

    } catch (Exception e) {
        System.out.println("❌ Error deleting student: " + e.getMessage());
    }
}



    
}
