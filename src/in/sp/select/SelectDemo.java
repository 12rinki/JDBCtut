package in.sp.select;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SelectDemo {
    static void main() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_tut","root","Rinki");
        PreparedStatement ps=con.prepareStatement("select * from register");
ResultSet rs= ps.executeQuery();
while ((rs.next())){
    String name1=rs.getString("name");
    System.out.println("Name : "+ name1);

    String email1=rs.getString("email");
    System.out.println("Email : "+email1);

    System.out.println("......................");

//    System.out.println("Name :"+ rs.getString("name"));
}
con.close();
}
}
