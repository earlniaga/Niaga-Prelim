
package niaga.prelim;

import java.util.Scanner;

public class NiagaPrelim {

    
    public static void main(String[] args){
      Scanner sc = new Scanner (System.in);
        double hw;
        double hoursw;
        
        System.out.print("Enter hourly wage: ");
        hw = sc.nextDouble();
        System.out.print("Enter hours worked :");
        hoursw = sc.nextDouble();
        
       double total = hw * hoursw;
                
     System.out.printf("Total daily pay: %.2f", total);
    }
    
}

    
    
    

