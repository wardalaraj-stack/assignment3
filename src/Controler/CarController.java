package Controler;

import Model.Car;
import Model.CarFactory;
import View.CarView;

import javax.swing.*;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController implements TimerListener {
    // The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;

    // The frame that represents this instance View of the MVC pattern
    public CarView frame;

    Garage cars = new CarFactory();

    public void startTimer() {
        this.timer.start();
    }


    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images. TODO Change this method to your needs.
     */

    void gas(int amount) {

        double gas = ((double) amount) / 100;
        for (Car car : cars) {
            car.gas(gas);
        }

    }

    void brake(int amount) {
        double brake = ((double) amount) / 100;
        for (Car car : cars) {
            car.brake(brake);
        }
    }

    void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }

    void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }
    }

    void startAllCars() {
        for (Car car : cars) {
            car.startEngine();
        }
    }

    void stopAllCars() {
        for (Car car : cars) {
            car.stopEngine();
        }
    }

    void turboOn() {
        for (Car car : cars) {
            car.setTurboOn();
        }
    }

    void tuboOff() {
        for (Car car : cars) {
            car.setTurboOff();
        }
    }
}
