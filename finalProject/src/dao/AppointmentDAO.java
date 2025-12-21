
package dao;
import java.sql.*;

public class AppointmentDAO {
    public static void book(String p,String d,String date){
        try{
            Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(
                    "insert into appointments values(0,?,?,?,?)");
            ps.setString(1,p);
            ps.setString(2,d);
            ps.setString(3,date);
            ps.setString(4,"Pending");
            ps.executeUpdate();
        }catch(Exception e){e.printStackTrace();}
    }
}
