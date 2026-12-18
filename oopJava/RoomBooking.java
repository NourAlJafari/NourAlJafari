
package projct.chat;


public class RoomBooking {
char roomType;
int night;
double roomRate=0;

    public RoomBooking() {
        roomType='S';
        night=1;
    }

    public RoomBooking(char roomType, int night) {
        this.roomType = roomType;
        this.night = night;
    }

    public char getRoomType() {
           char upTYPE = Character.toUpperCase(roomType);
        if (upTYPE == 'D' || upTYPE == 'S') {
            this.roomType = upTYPE;
        } else {
            System.out.println("invalid values!");
        }
    
        return roomType;
    }

    public void setRoomType(char roomType) {
        
        this.roomType = roomType;
    }

    public int getNight() {
        
        return night;
    }

    public void setNight(int night) {
        this.night = night;
    }
    
public double getroomRate(){
 
    if (roomType=='s'||roomType=='S'){
        roomRate=45.0;
        
    }
    if (roomType=='d'||roomType=='D'){
    roomRate=75.0;
}
return roomRate;
}

public double getStayCost(){
    double stayCost=0.0;
    if (night>=1 &&night<=3){
        stayCost=night * getroomRate();
    }
    else if(night>=4 && night<=7 ){
        stayCost=night * getroomRate() *0.9;
    }
    else if ( night >=8 && night<=14) {
      stayCost=night * getroomRate() * 0.8;
    }
    return stayCost;
}
public double gettotalBill(){
   double totalBill=0;
    totalBill=getroomRate()+getStayCost();
    return totalBill;
}


}


package projct.chat;

import java.util.Scanner;

public class NewClass {
    public static void main(String[] args) {
        Scanner in=new Scanner (System.in);
        RoomBooking[] R=new RoomBooking[4];
        for (int i = 0; i < R.length; i++) {
            R[i]=new RoomBooking();
                    
            System.out.print("enter room type!");
            R[i].setRoomType(in.next().charAt(0));
            
            System.out.println("enter how many nights :");
            R[i].setNight(in.nextInt());
            
            System.out.println(R[i].gettotalBill());
        }
        
        
    }
    
}
