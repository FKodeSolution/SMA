
package kalyanamcollection;

import java.sql.SQLException;
import java.util.Scanner;
import static kalyanamcollection.KalyanamService.km;

/**
 *
 * @author Admin
 */
public class KalyanamService {
       static Scanner sc = new Scanner(System.in);
        static Scanner sc1 = new Scanner(System.in);
       static  KalyanamModel km = new KalyanamModel();
       static KalyanamDAO kd = new KalyanamDAO();
       
    public KalyanamService() throws ClassNotFoundException, SQLException {
       
        System.out.println("1 for moie");
        System.out.println("2 for search by name");
        System.out.println("3 for search by area");
        System.out.println("4 total collection");
        int opt = sc.nextInt();
        
      
        if(opt==1)
        {
       KalyanamService.moie();
       
        }
        else if(opt==2)
        {
        
         KalyanamService.sname();
        }
        else if(opt==3)
        {
        
        KalyanamService.sarea();
        }
        
    }
    
    public static void moie() throws ClassNotFoundException, SQLException{
        
        System.out.println("Enter your Name");
        String name = sc1.next();
        System.out.println("Enter your area");
        String area = sc1.next();
        System.out.println("Enter your amount");
        long amount = sc.nextLong();
        km.setName(name);
        km.setArea(area);
        km.setAmount(amount);
        
        KalyanamDAO dao = new KalyanamDAO();
        dao.save(km);
        
        
    
    }
    
    public static void sname() throws ClassNotFoundException, SQLException
    {
        System.out.println("Enter your name : ");
        String nname = sc1.next();
        km.setName(nname);
        kd.selectByName(km);
    
    
    
    }
    
    public static void sarea() throws ClassNotFoundException, SQLException
    {
        System.out.println("ENTER THE AREA : ");
        String sarea = sc1.next();
        km.setArea(sarea);
        kd.selectByArea(km);
    
    
    
    
    }
    
 

}
