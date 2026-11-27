package in.sp.delete;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeleteDemo {
    static void main() throws Exception{
        String email1="ruhi@gmail.com";
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_tut","root","Rinki");
        PreparedStatement ps= con.prepareStatement("delete from register where email=?");
        ps.setString(1,email1);
        int count=ps.executeUpdate();
        if(count>0){
            System.out.println("SuccessFully delete");
        }
        else{
            System.out.println("Not Deleted");
        }
        con.close();;

    }
}
