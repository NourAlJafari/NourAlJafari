
package projct.chat;

public class Electricity {
private String type;
private double unite ;
private double bill;

    public Electricity() {
        type ="None";
        unite=0;
        bill=0;
    }

    public Electricity(String type, double unite) {
        this.type = type;
        this.unite = unite;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getUnite() {
        return unite;
    }

    public void setUnite(double unite) {
        this.unite = unite;
    }

    public double getBill() {
        return bill;
    }

    public void setBill(double bill) {
        this.bill = bill;
    }
public double CalculateBille(){
    if (type.equalsIgnoreCase("A")){
        bill=unite*0.5;
    }
    if (type.equalsIgnoreCase("B")){
        bill=unite*0.3;
    }
    if(type.equalsIgnoreCase("C")){
        bill=unite*0.2;
    }
    return bill;
}

    @Override
    public String toString() {
        return "Electricity{" + "type=" + type + ", unite=" + unite + ", bill=" + bill + '}';
    }
 
    
    
}
-----------------------------------------------------------------------

package projct.chat;

import java.util.Scanner;


public class ElectricityTest {
    public static void main(String[] args) {
        Scanner in=new Scanner (System .in);
        double total=0;
        
        Electricity[ ]E=new Electricity[3];
        for (int i = 0; i < E.length; i++) {
          E[i]=new Electricity();
          
            System.out.print("Enter type"+(i+1)+" of Electricity : ");
            E[i].setType(in.next());
            
            System.out.print(" enter the units !");
            E[i].setUnite(in.nextDouble());
            
            System.out.println(E[i].CalculateBille());
      
        }
    }
   

    
}
