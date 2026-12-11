package Controler;

import Model.Garage;
import java.util.Random;

// The controller receives input and delegates the simulation work to the model.
// New: no CarView field, DrawPanel access or direct Car loops.
public class CarController {
    private final Garage onlyGarage;
    private final TimerListener timerListener;
    private final Random random = new Random();

    public CarController(Garage garage) {
        this.onlyGarage = garage;
        // Pass a task to the timer, not a reference to Garage.
        // The lambda body runs later, once per timer event.
        timerListener = new TimerListener(() -> {
            onlyGarage.updateCars();
        });
    }

    public void gasPressed(int amount) {
        // Convert GUI values (0-100) to the model's range (0.0-1.0).
        double gas = amount / 100.0;
        onlyGarage.gasAll(gas);
    }

    public void brake(int amount) {
        double brakeAmount = amount / 100.0;
        onlyGarage.brakeAll(brakeAmount);
    }

    public void turnLeftPressed() {
        onlyGarage.turnAllLeft();
    }

    public void turnRightPressed() {
        onlyGarage.turnAllRight();
    }

    public void startAllCarsPressed() {
        onlyGarage.startAllCars();
    }

    public void stopAllCarsPressed() {
        onlyGarage.stopAllCars();
    }

    public void turboOnPressed() {
        onlyGarage.turboOn();
    }

    public void tuboOffPressed() {
        onlyGarage.turboOff();
    }

    public void addCarPressed() {
        // Keep the latest team's random choice: nextInt(2) returns 0 or 1.
        int carType = random.nextInt(2);
        onlyGarage.addCar(carType);
    }

    public void removeCarPressed() {
        onlyGarage.removeCar();
    }

    public void startTimer() {
        timerListener.startTimer();
    }

    public void stopTimer() {
        timerListener.stopTimer();
    }
}
