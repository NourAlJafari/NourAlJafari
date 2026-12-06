
package nour;

public class CarPark
{
private String prakType;
    private double partTime;
    private double fees;

    public CarPark() {
        fees=0;
        prakType="None";
        partTime=0;
    }

    public CarPark(String prakType, double partTime) {
        this.prakType = prakType;
        this.partTime = partTime;
        this.fees=CalculateFees();
      
    }

    public String getPrakType() {
        return prakType;
    }

    public void setPrakType(String prakType) {
        this.prakType = prakType;
    }

    public double getPartTime() {
        return partTime;
    }

    public void setPartTime(double partTime) {
        this.partTime = partTime;
    }

    public double getFees() {
       
        return fees;  }

    public void setFees(double fees) {

        this.fees = fees;
    }

    public double CalculateFees() {
        if (prakType.equalsIgnoreCase("A") ) {
            fees = 3.0 * partTime;
        }
        if(prakType.equalsIgnoreCase("B" ) ) {
            fees = 2.0 * partTime;
        }
        if (prakType.equalsIgnoreCase("C") ) {
            fees = 1.0 * partTime;
        }
       
        
        return fees;
    }

}
-------------------------------------------------------------

package nour;

import java.util.Scanner;

public class testcarpart {
    public static void main(String[] args) {
        Scanner in=new Scanner (System.in);
        CarPark []CP=new CarPark[3];
        for (int i = 0; i < CP.length  ; i++) {
            CP[i]=new CarPark();
            
            System.out.println((i+1)+ " ENTER PARK TYPE :");
            CP[i].setPrakType(in.next());
            
            System.out.println("Enter the time:");
            CP[i].setPartTime(in.nextDouble());
            
            System.out.println("Total ");
            System.out.println(CP[i].CalculateFees());
        }
        
      
                
    }
    
}
