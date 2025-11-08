package org.example;

//1.import package
import com.mysql.cj.x.protobuf.MysqlxPrepare;

import java.sql.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws  Exception {

        //2. load and refister driver (not necessary for no a days )
        // Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/jdncConncetivity";
        String user = "root";
        String password = "0000";

        //3.create connection
        Connection connection = DriverManager.getConnection(url, user, password);
        System.out.println("connection established");

        //4 create statement
        Statement st  = connection.createStatement();
        String sql = "select sname from student where id = 4";

        ResultSet rs = st.executeQuery(sql);

        try{
            rs.next();
            String student_name = rs.getString("sname");
            System.out.println("Student name is " + student_name);
        }catch (Exception e) {
            System.out.println("no record found");
        }

        // print all data
        String sql2 = "select * from student";
        ResultSet rs2 = st.executeQuery(sql2);

        while(rs2.next()){
            System.out.println("name : " + rs2.getString("sname") + "  age : " + rs2.getInt("age"));
        }
        //insert
        String sql3  = "insert into student values(5,'raviraj5',24)";
        st.execute(sql3);

        //delete
        String sql4 = "delete from student where id = 5";
        st.execute(sql4);

        //update
        String sql5 = "update student set sname='king' where id = 1";
        st.execute(sql5);

//--------------------------------------------------------------------------------------------------------------------

        //prepared statement
        //without this inserting will be difficult , so much careful about "" so
        int userID = 6;
        String userName = "rakesh";
        int userAge  = 23;
        String sql6 = "insert into student values (? , ? , ?)" ;

        PreparedStatement pst1 = connection.prepareStatement(sql6);
        pst1.setInt(1,userID);
        pst1.setString(2,userName);
        pst1.setInt(3,userAge);
        pst1.execute();

        connection.close();
        System.out.println("connection closed.");
    }
}