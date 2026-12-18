package newpackage;

public class elevator {

    char speed;
    int floors;
    double FloorCost;
    double SpeedCost;
    double totalcost;

    public elevator() {
        speed = 4;
        floors = 'F';
    }

    public elevator(char speed, int floors) {
        this.speed = speed;
        this.floors = floors;
    }

    public char getSpeed() {

        return speed;
    }

    public void setSpeed(char speed) {
        char upspeed = Character.toUpperCase(speed);
        if (upspeed == 'F' || upspeed == 'S') {
            this.speed = upspeed;
        } else {
            System.out.println("invalid values!");
        }
    }

    public int getFloors() {
        return floors;
    }

    public void setFloors(int floors) {
        if (floors >= 1 && floors <= 20) {
            this.floors = floors;
        } else {
            System.out.println("invalid floor!");
        }
    }

    public double SpeedCost() {
        if (speed == 'f' || speed == 'F') {
            SpeedCost = 3000;
        }
        if (speed == 'S' || speed == 's') {
            SpeedCost = 1500;
        }
        return SpeedCost;
    }

    public double FloorCost() {
        if (floors >= 1 && floors <= 5) {
            FloorCost = floors * 2000;
        } else if (floors >= 6 && floors <= 10) {
            FloorCost = floors * 1500;
        } else if (floors > 11 && floors <= 20) {
            FloorCost = floors * 1000;
        }
        if (SpeedCost == 0) {
            FloorCost = 0;
        }

        return FloorCost;

    }

    public double Totalcost() {
        totalcost = FloorCost + SpeedCost + 100;
        return totalcost;
    }

}


package newpackage;

 import java.util.Scanner;

public class main {
   

    public static void main(String[] args) {
        
        Scanner in=new Scanner (System .in);
        
              elevator arr[] = new elevator[4];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=new elevator();
            System.out.println("elevator "+(i+1));
            System.out.print("enter the floor : ");
            arr[i].setFloors(in.nextInt());
            System.out.print("enter the speed: ");
            arr[i].setSpeed(in.next().charAt(0));
            System.out.println(arr[i].SpeedCost());
            System.out.println(arr[i].FloorCost());
            System.out.println(arr[i].Totalcost());
        }
    }
}
