package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentDAO {
	private static Scanner sc = new Scanner(System.in);
    private static Connection conn = null;
    
    public StudentDAO() {
		// TODO Auto-generated constructor stub
    	try {
            establishConnection();            
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        } 
	}
    
    private static void establishConnection() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBCTest?user=root&password=root");
    }
    
   
    
    public static void insertStudent(/*int id,*/ String nm,String eml,int age,long mb) throws SQLException {
    	String insert = "insert into jdbctest.student_management_system2(Student_Name,Student_Email,Student_age,Student_Mob_No) values(?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(insert);
//		ps.setInt(1, id);
		ps.setString(1, nm);
		ps.setString(2, eml);
		ps.setInt(3, age);
		ps.setLong(4, mb);
		int rs = ps.executeUpdate();
		if(rs!=0)
			System.out.println("Data inserted into student_management_system2 successfully !!");
		else
			System.out.println("Data not inserted !!");
    }
    
    public static void updateStudentByMobNo(long mb,String eml) throws SQLException {
   	 	String update = "update student_management_system2 set Student_Email= ? where Student_Mob_No=?";
        PreparedStatement ps = conn.prepareStatement(update);
        ps.setString(1, eml);
        ps.setLong(2, mb);
        int rs = ps.executeUpdate();
        
        if(rs!=0)
			System.out.println("Student-email Updated in student_management_system2 successfully !!");
		else
			System.out.println("No Record Deleted !! No such student found !! Retry with Correct Mobile-No. !!");
   }
    
    public static void deleteStudentByID(int id) throws SQLException {
    	 String delete = "delete from student_management_system2 where Student_ID=?";
         PreparedStatement ps = conn.prepareStatement(delete);
         ps.setInt(1, id);
         int rs = ps.executeUpdate();
         
         if(rs!=0)
 			System.out.println("Data deleted from student_management_system2 successfully !!");
 		else
 			System.out.println("No Record Deleted !! No such student found !! Retry with Correct ID !!");
    }
    
    public static void viewAllStudents() throws SQLException{
    	String query="select * from jdbctest.student_management_system2";
    	PreparedStatement ps=conn.prepareStatement(query);
    	
        ResultSet rs = ps.executeQuery();
        
        if (rs.isBeforeFirst()) {
        	System.out.println("Student Data existed");
            System.out.println("----------------------------------------------------------------------------------");
            
            while (rs.next()) {
            	System.out.print("Id: " + rs.getInt("Student_ID"));
                System.out.print("\t|Name: " + rs.getString("Student_Name"));
                System.out.print("Email: " + rs.getString("Student_Email"));
                System.out.println("\t|Mob-no.: " + rs.getLong("Student_Mob_No"));
                System.out.println("----------------------------------------------------------------------------------");
            }
        } else {
            System.out.println("No records to display !!");
        }
    }
}
