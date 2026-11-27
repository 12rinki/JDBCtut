package JdbcStart;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Tut1 {
    static void main() throws Exception {

        String name1="Yasica";
        String email1="yasica@gmail.com";
        String pass1="yesica123";
        String gender1="Female";
        String city1="Delhi";


            Class.forName("com.mysql.cj.jdbc.Driver");

       Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_tut","root","Rinki");
        PreparedStatement ps= con.prepareStatement("insert into register values (?,?,?,?,?)");

        ps.setString(1,name1);
        ps.setString(2,email1);
        ps.setString(3,gender1);
        ps.setString(4,gender1);
        ps.setString(5,city1);
       int i= ps.executeUpdate();


       if(i>0){
           System.out.println("success");
       }
       else {
           System.out.println("fail");
       }
    }

}
