package com.StudentManagement.StudentManagementSystem.Studentmanager;

import java.sql.*;

public class studentDao {
    public  static boolean InsertStudentToDB(student st) throws SQLException {

        boolean flag=false;
        Connection con=ConnectionProvider.createC();
        String sql="insert into students(sname,sphone,scity) values(?,?,?)";
        PreparedStatement psp=con.prepareStatement(sql);

        // set the values of parameter
        psp.setString(1,st.getStudentName());
        psp.setString(2,st.getStudentPhone());
        psp.setString(3,st.getStudentCity());
        psp.executeUpdate();
        flag=true;
        return flag;

    }

    public static boolean deleteStudent(int id) throws SQLException {

        boolean flag=false;
        Connection con=ConnectionProvider.createC();
        String sql="delete from students  where sid=?";
        PreparedStatement psp=con.prepareStatement(sql);

        // set the values of parameter
        psp.setString(1,String.valueOf(id));

        psp.executeUpdate();
        flag=true;
        return flag;

    }

    public static void showallStudents() throws SQLException {

        boolean flag=false;
        Connection con=ConnectionProvider.createC();
        String sql="select * from students";
       Statement st= con.createStatement();
       ResultSet set=st.executeQuery(sql);

       while(set.next()){

           int sid=set.getInt(1);
           String sname=set.getString(2);
           String sphone=set.getString(3);
           String scity=set.getString(3);
           System.out.println("ID : " + sid );
           System.out.println("NAME : " + sname );
           System.out.println("PHONE : " + sphone );
           System.out.println("CITY : " + scity );
           System.out.println("-----------------------------------------------");

       }
//       return rs;


    }
}
