package Controler;

import Model.Car;
import Model.Garage;
import View.CarView;

import javax.swing.*;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController implements TimerListener {


    // The frame that represents this instance View of the MVC pattern
    public CarView frame;
    private final Garage onlyGarage;


    public CarController(Garage garage) {
        this.onlyGarage = garage;
    }


    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images. TODO Change this method to your needs.
     */

    void gas(int amount) {

        double gas = ((double) amount) / 100;
        for (Car car : onlyGarage.getCars()) {
            car.gas(gas);
        }

    }

    void brake(int amount) {
        double brake = ((double) amount) / 100;
        for (Car car : onlyGarage.getCars()) {
            car.brake(brake);
        }
    }

    void turnLeft() {
        for (Car car : onlyGarage.getCars()) {
            car.turnLeft();
        }
    }

    void turnRight() {
        for (Car car : onlyGarage.getCars()) {
            car.turnRight();
        }
    }

    void startAllCars() {
        for (Car car : onlyGarage.getCars()) {
            car.startEngine();
        }
    }

    void stopAllCars() {
        for (Car car : onlyGarage.getCars()) {
            car.stopEngine();
        }
    }

    void turboOn() {
        for (Car car : onlyGarage.getCars()) {
            car.setTurboOn();
        }
    }

    void tuboOff() {
        for (Car car : onlyGarage.getCars()) {
            car.setTurboOff();
        }
    }
}
