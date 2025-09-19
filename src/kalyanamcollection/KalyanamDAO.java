
package kalyanamcollection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class KalyanamDAO {
    
    
    public void save(KalyanamModel data) throws ClassNotFoundException, SQLException{
    
        Class.forName("org.postgresql.Driver");
        
        String url = "jdbc:postgresql://localhost:5432/javaproj";
        String user = "postgres";
        String password = "1922"; 
        
       Connection con = DriverManager.getConnection(url, user, password);
        PreparedStatement ps = con.prepareStatement("insert into kalyanam (name,area,amount)values(?,?,?)");
        
        ps.setString(1, data.getName());
        ps.setString(2, data.getArea());
        ps.setLong(3, data.getAmount());
        
        int check = ps.executeUpdate();
        
        
    
    }
    
    public void selectByName(KalyanamModel data) throws ClassNotFoundException, SQLException{
    
         Class.forName("org.postgresql.Driver");
        
        String url = "jdbc:postgresql://localhost:5432/javaproj";
        String user = "postgres";
        String password = "1922";
        
       Connection con = DriverManager.getConnection(url, user, password);
        PreparedStatement ps = con.prepareStatement("select * from kalyanam where name = ?");
        
        ps.setString(1, data.getName());

        
            ResultSet rs = ps.executeQuery();
        
        while(rs.next())
        {
        String str = rs.getString("name");
        String st = rs.getString("area");
        long lo = rs.getLong("amount");
            System.out.println(str+"::"+st+"::"+lo);
        }
    
    
    }
    
     public void selectByArea(KalyanamModel data) throws ClassNotFoundException, SQLException{
         
         Class.forName("org.postgresql.Driver");
         
         String url = "jdbc:postgresql://localhost:5432/javaproj";
         String use = "postgres";
         String password = "1922";
         
         Connection con = DriverManager.getConnection(url, use, password);
         PreparedStatement ps =con.prepareStatement("select * from kalyanam where area = ?");
         ps.setString(1, data.getArea());
         
          ResultSet rs = ps.executeQuery();
        
        while(rs.next())
        {
        String str = rs.getString("name");
        String st = rs.getString("area");
        long lo = rs.getLong("amount");
            System.out.println(str+"::"+st+"::"+lo);
        }
    
                 
    
    
    }
     

}
