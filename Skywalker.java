import java.util.Scanner;
// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Skywalker {
  
    
    public static void main(String[] args) {
       int jobs; 
        float totalcost; 
        double materialcost; 
        double totalcostforalljobs;
       double traveltime = 0;
       
    double labor_rate = 40.5;
    double travel_rate = 5.75;
    double taxes = 0.0825;
    String no = "no";
    
       
        
        Scanner Scan = new Scanner(System.in);
        System.out.println("Hello, Welcome to the Henderson's Repair Services!");
     
     while( traveltime < 1.5 ){ 
     
     System.out.println(" How many Hours will it take for us to get there? (-1 to end the loop)");
     traveltime = Scan.nextDouble(); 
     
     if (traveltime > 1.5  ){
        System.out.println("We do not accept any jobs that are more than 1.5 hours away from our company");
        
     }
        else if(traveltime == -1 ) {
            System.exit(0);
        }
    else {
            System.out.println("What is the name of job? ");
            String jobName = Scan.next(); 
            System.out.println("How many materials do you need for " + jobName + "?"); 
            int materialCount = Scan.nextInt();
            
           for (int x = 1; x <= materialCount; x++) {
            System.out.println("Enter details for material " + x + ":");

            System.out.print("Material Name: ");
            String name = Scan.next();

            System.out.print("Quantity: ");
            int quantity = Scan.nextInt();

            System.out.print("Cost: ");
            double cost = Scan.nextDouble();
            Scan.nextLine();
             materialcost = (quantity * cost);
            
           System.out.print("How many hours  will the job take? " );
            double timejobs = Scan.nextDouble(); 
  
            System.out.println("Are you a veteran (yes/no)? ");
             String veterans = Scan.next(); 
        
        
            System.out.println ("Are you a senior (yes/no)? ");
             String senior = Scan.next();
              
              
            System.out.println("The total is "+  computeBill( traveltime,  timejobs, materialcost));
           }
        
        
     }   
    }
} //public static void main 
 public static double computeBill(double traveltime, double timejobs, double materialcost) {
double total; 
 total =  materialcost +(traveltime * 5.75) + (timejobs * 40.5); 
 return total;
}
 }// public main