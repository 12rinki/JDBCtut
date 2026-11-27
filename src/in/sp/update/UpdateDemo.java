package in.sp.update;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateDemo {
    static void main() throws Exception {
        String city1="Pune";
        String email1="ruhi@gmail.com";
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_tut","root","Rinki");
        PreparedStatement ps= con.prepareStatement("update register set city=? where email=?");
        ps.setString(1,city1);
        ps.setString(2,email1);
        int count=ps.executeUpdate();

        if(count>0){
            System.out.println("Updated");
        }
        else{
            System.out.println("Not Updated");
        }
        con.close();

    }
}
