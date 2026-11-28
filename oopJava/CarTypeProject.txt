
package edu.zuj.oop.we;

public class Engine {
    private int cylenders;
    private int capacity;
    private int hp;
    
    public Engine(){
        
    }

    public Engine(int cylenders, int capacity, int hp) {
        this.cylenders = cylenders;
        this.capacity = capacity;
        this.hp = hp;
    }

    public int getCylenders() {
        return cylenders;
    }

    public void setCylenders(int cylenders) {
        this.cylenders = cylenders;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    @Override
    public String toString() {
        return "Engine{" + "cylenders=" + cylenders + ", capacity=" + capacity + ", hp=" + hp + '}';
    }

   
  
}
package edu.zuj.oop.we;

public class Car {
private int year;
private String color; 
private String type;

private Engine engine ;
    
public Car(){
    
}

    public Car(String type,int year, String color, Engine engine) {
        this.year = year;
        this.color = color;
        this.engine = engine;
        this .type=type;
        
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    

    @Override
    public String toString() {
        return "Car{" + "year=" + year + ", color=" + color + ", engine=" + engine + '}';
    }
    package edu.zuj.oop.we;

import java.util.Scanner;

public class TestCar {
    public static void main(String[] args) {
        Engine e=new Engine( 4,2000,200);
        Car c1=new Car("Mercedes benz", 2023,"Black", e);
        System.out.println(c1);
          Car c2=new Car();
            Scanner in=new Scanner (System .in);
            System.out.println("Enter the type of Car:");
            c2.setType(in.next());
            System.out.println("enter years of made: ");
            c2.setYear(in.nextInt());
            System.out.println("enter color of car:");
            c2.setColor(in.next());
           Engine e2=new Engine( 4,2000,200);
           c2.setEngine(e2);
           
            
        System.out.println(c2);
    }
}
