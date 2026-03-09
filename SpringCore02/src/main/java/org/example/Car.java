package org.example;

public class Car {
    Engine engine;

    public void setEngine(Engine engine) {
        this.engine = engine;
    }
    void run(){
        int start= engine.start();
        if(start>0){
            System.out.println("Car is ready to move");
        }else
            System.out.println("Car is not ready...");
    }
}
