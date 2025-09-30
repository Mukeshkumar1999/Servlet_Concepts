package org.example;

public class Car {

   private Engine engine;

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void drive(){
        int start = engine.Start();
        if(start >= 1){
            System.out.println("Car is moving State :" + start );
        }else{
            System.out.println("Car is Stop");
        }
    }
}
