package Controler;

import Model.Car;
import Model.Garage;
import View.CarView;

import java.awt.event.ActionEvent;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 *
 * responsiblities :
 * - take input and tell timeListner to send update signale
 * - tell Listner if list cars has changed
 *
 */

public class CarController implements TimerListener {


    // The frame that represents this instance View of the MVC pattern
    public CarView frame;
    private final Garage onlyGarage;

    public Garage getOnlyGarage() {
        return onlyGarage;
    }

    public CarController(Garage garage) {
        this.onlyGarage = garage;
    }



    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images.
     * TODO Change this method to your needs.
     */

    public void gasPressed(int amount) {
        double gas = ((double) amount) / 100;
        for (Car car : onlyGarage.getCars()) {
            car.gas(gas);
        }
    }

    public void brake(int amount) {
        double brake = ((double) amount) / 100;
        for (Car car : onlyGarage.getCars()) {
            car.brake(brake);
        }
    }

    public void turnLeftPressed() {
        for (Car car : onlyGarage.getCars()) {
            car.turnLeft();
        }
    }

    public void turnRightPressed() {
        for (Car car : onlyGarage.getCars()) {
            car.turnRight();
        }
    }

    public void startAllCarsPressed() {
        for (Car car : onlyGarage.getCars()) {
            car.startEngine();
        }
    }

    public void stopAllCarsPressed() {
        for (Car car : onlyGarage.getCars()) {
            car.stopEngine();
        }
    }

    public void turboOnPressed() {
        for (Car car : onlyGarage.getCars()) {
            car.setTurboOn();
        }
    }

    public void tuboOffPressed() {
        for (Car car : onlyGarage.getCars()) {
            car.setTurboOff();
        }
    }

    //TODO connect those.
    public void addCarPressed() {
        for (Car car : onlyGarage.getCars()) {
            onlyGarage.addCar();
        }
    }
    public void removeCarPressed() {
        for (Car car : onlyGarage.getCars()) {
            onlyGarage.removeCar();
        }
    }


    //TODO Change Timer actions.

    @Override
    public void startTimer() {

    }

    @Override
    public void stopTimer() {

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        TimerListener.super.actionPerformed(e);
    }
}
