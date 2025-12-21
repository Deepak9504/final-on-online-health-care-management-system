package dao;

import java.sql.*;

public class UserDAO {
    public static boolean register(String n,String e,String p,String r){
        try{
            Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(
                    "insert into users values(0,?,?,?,?)");
            ps.setString(1,n);
            ps.setString(2,e);
            ps.setString(3,p);
            ps.setString(4,r);
            ps.executeUpdate();
            return true;
        }catch(Exception ex){return false;}
    }

    public static boolean login(String e,String p){
        try{
            Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(
                    "select * from users where email=? and password=?");
            ps.setString(1,e);
            ps.setString(2,p);
            ResultSet rs=ps.executeQuery();
            return rs.next();
        }catch(Exception ex){return false;}
    }
}
