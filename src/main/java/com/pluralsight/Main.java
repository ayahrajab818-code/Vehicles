package com.pluralsight;

public class Main {
    public static void main(String[] args) {

        Moped slowRide = new Moped("Pink", 1, 5, 3);
        Car car = new Car("Cyan", 5, 400, 50);
        SemiTruck truck = new SemiTruck("Black", 2, 200, 300);
        Hovercraft hv = new Hovercraft("Orange", 10, 100, 120);

        System.out.println("Moped Color: " + slowRide.getColor());
        System.out.println("Car Fuel Capacity: " + car.getFuelCapacity());
        System.out.println("SemiTruck Color: " + truck.getColor());
        System.out.println("Hovercraft Fuel Capacity: " + hv.getFuelCapacity());
    }
}


