import java.util.*; 
import java.text.*; 
class CheckSeason 
{ 
    public static void main(String args[]) 
    { 
        Scanner s=new Scanner(System.in); 
        System.out.println("Shiva Pandey 2102051 IT-C1");         System.out.println("Enter the month and day");         int m=s.nextInt(); 
        int d=s.nextInt(); 
         
         
        SimpleDateFormat f=new SimpleDateFormat("MM-dd"); 
        f.setLenient(false); 
                 try 
        { 
            Date date=f.parse(m+"-"+d); 
             
                if(date.after(f.parse("04-21")) && date.before(f.parse("06-21")))
                {                    
                     System.out.println("Spring"); 
                } 
                else if(date.after(f.parse("06-20")) && (date.before(f.parse("09-23")))) 
                { 
                    System.out.println("Summer"); 
                } 
                else if(date.after(f.parse("09-22")) && date.before(f.parse("12-22"))) 
                { 
                    System.out.println("Fall"); 
                } 
                else System.out.println("Winter"); 
        }catch(Exception e){ 
            System.out.println("Invalid month/date "+e); 
        } 
             } 
} 
