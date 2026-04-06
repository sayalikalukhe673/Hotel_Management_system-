package Hotel;
import java.sql.*;


public class conn {
	Connection con;
	 public  Statement st;
	
	  conn()
	    {
	      try
	      {
	      //Class.forName("com.mysql.cj.jdbc.Driver");
	    	  Class.forName("com.mysql.cj.jdbc.Driver");
	      con=DriverManager.getConnection("jdbc:mysql://localhost/Hotel_Management","root","srushti");
	      st=con.createStatement();

	      }
	      catch(Exception e)
	      {
	       e.printStackTrace();

	      }
	    }
	}


