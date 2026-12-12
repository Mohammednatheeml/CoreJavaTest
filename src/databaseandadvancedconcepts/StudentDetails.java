package databaseandadvancedconcepts;


import java.sql.*;

public class StudentDetails {

    public static void main(String[] args) {
    	
    	try {
  

    	String url = "jdbc:mysql://localhost:3306/college"; 
		String userName = "root";
		String passWord = "root";
		String query = "select * from student";
		//Connection => Represents connection with database
		//DriverManager => It manages JDBC drivers and helps establish a connection with the database.
		 
		
		Connection con = DriverManager.getConnection(url,userName,passWord);
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery(query); 
		

	      
	    while (rs.next()) {
	    	System.out.println("ID: " + rs.getInt("id"));
	        System.out.println("Name: " + rs.getString("name"));
	        System.out.println("Age: " + rs.getInt("age"));
	        System.out.println("-------------------");
	      }

	         
	            rs.close();
	      

	        } catch (Exception e) {
	            System.out.println(e);
	        }
    }
}
