package Controler;

import Model.Car;
import Model.Garage;
import View.CarView;
import View.DrawPanel;

import java.util.Random;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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

public class CarController {


    // The frame that represents this instance View of the MVC pattern
    public CarView frame;
    private final Garage onlyGarage;
    private final int delay = 50;
    private Timer timer = new Timer(delay, new TimerListener());
    private Random rn = new Random();
    public void startTimer() {       
        this.timer.start();
    }

    public Garage getOnlyGarage() {
        return onlyGarage;
    }

    public CarController(Garage garage) {
        this.onlyGarage = garage;
    }

    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
                        if (onlyGarage.getCars().isEmpty()) {
                if (!DrawPanel.carPointList.isEmpty()) {
                    DrawPanel.carPointList.removeLast();
                }
                if (!DrawPanel.carNames.isEmpty()) {
                    DrawPanel.carNames.removeLast();
                }
                frame.drawPanel.revalidate();
                frame.drawPanel.repaint();
            }
            for(int i = 0; i < onlyGarage.getCars().size(); i++){
                Car car = onlyGarage.getCars().get(i);
                car.move();               
                int x = (int) Math.round(car.getX());
                int y = (int) Math.round(car.getY());
                car.collision(frame.X, frame.Y, 100, 60);
                frame.drawPanel.moveit(i, x, y, onlyGarage.getCars().size(), car.getModelName());
                // repaint() calls the paintComponent method of the panel
                frame.drawPanel.revalidate();
                frame.drawPanel.repaint();
            }
             
        }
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
        onlyGarage.addCar();
    }
    public void removeCarPressed() {
        onlyGarage.removeCar();
    }


    //TODO Change Timer actions.

}

