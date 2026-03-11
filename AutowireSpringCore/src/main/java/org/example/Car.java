package org.example;

public class Car {
    Engine engine;

    public Car() {
    }

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    void run(){
        int i= engine.start();
        if(i>0){
            System.out.println("Car is ready to move");
        }else System.out.println("not ready");
    }
}
