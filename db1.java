import java.sql.*;

public class db1{
    public static void main(){
        try(Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/college","root","root")){
            PreparedStatement ps= con.prepareStatement("drop table student");
            ps.executeUpdate();
            ps= con.prepareStatement("create table student(roll int(2), name varchar(50), sec varchar(4), grade float(4))");
            ps.executeUpdate();
            ps=con.prepareStatement("insert into student values(99, 'vivaan', 'Am2', 9.53)");
            ps.executeUpdate();
            ps=con.prepareStatement("insert into student values(10, 'vi', 'Aa2', 9.00)");
            ps.executeUpdate();
            ps=con.prepareStatement("insert into student values(95, 'vin', 'x2', 8.0)");
            ps.executeUpdate();
            ps=con.prepareStatement("insert into student values(5, 'viva', 's1', 8.7)");
            ps.executeUpdate();
            ps=con.prepareStatement("select * from student");
            ResultSet rs=ps.executeQuery();
            while (rs.next()){
                System.out.println(rs.getInt("roll") + " "+  rs.getString("name")+ " "+  rs.getString("sec")+ " "+ rs.getFloat("grade"));
                //rs=rs.next();
            }
        }catch(Exception e){
            System.out.print(e);
        }

    }
}