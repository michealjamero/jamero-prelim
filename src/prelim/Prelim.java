
package prelim;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Prelim {

    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

double kilo,weight;
double total = 0 ;

        System.out.print("Enter price per kilogram of rice: ");
        kilo = sc.nextDouble();
        System.out.print("Enter weight purchased (kg): ");
        weight = sc.nextDouble();
        
        total = weight * kilo;
        
        DecimalFormat df = new DecimalFormat("0.00");
        
        System.out.println("Total cost: "+ df.format(total));







    }
    
}
