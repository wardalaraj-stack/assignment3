package Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// The model owns the collection and the simulation rules.
public class Garage {
    private static final int MAX_CARS = 10;
    private final List<Car> cars = new ArrayList<>();
    private final CarFactory carFactory;
    // Observer: store observers instead of references to Swing views.
    private final List<GarageObserver> observers = new ArrayList<>();
    private final int maxX;
    private final int maxY;

    // The default constructor keeps the existing 800 x 560 simulation layout.
    public Garage() {
        this(new CarFactory());
    }

    public Garage(CarFactory carFactory) {
        this(carFactory, 700, 500);
    }

    // New: the application supplies logical movement limits.
    public Garage(CarFactory carFactory, int maxX, int maxY) {
        if (maxX < 0 || maxY < 0) {
            throw new IllegalArgumentException("Movement limits must be non-negative");
        }
        this.carFactory = carFactory;
        this.maxX = maxX;
        this.maxY = maxY;
    }

    public void addCar(int type) {
        // Keep the team's ten-car limit and do not notify on a failed addition.
        if (cars.size() >= MAX_CARS) {
            return;
        }
        // New: use different initial slots to make stationary cars visible.
        // Cars can still overlap during the simulation; car-car collisions are optional.
        int index = cars.size();
        // Ten slots: five on the first row and five on the second.
        int column = index;
        int row = 0;
        if (index >= 5) {
            column = index - 5;
            row = 1;
        }
        double x = column * (maxX / 5.0);
        double y = row * (maxY / 2.0);
        Car newCar = carFactory.addCar(type, x, y);
        cars.add(newCar);
        notifyObservers();
    }

    public void removeCar() {
        // Keep the team's decision to remove the last car.
        if (cars.isEmpty()) {
            return;
        }
        int lastIndex = cars.size() - 1;
        cars.remove(lastIndex);
        notifyObservers();
    }

    public List<Car> getCars() {
        // Callers can read the current list, but cannot add or remove items directly.
        // The individual Car objects are still mutable.
        return Collections.unmodifiableList(cars);
    }

    // New: a view or another interested component can subscribe to changes.
    public void addObserver(GarageObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(GarageObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        // Copy the observer list so a callback can safely unsubscribe itself.
        List<GarageObserver> copy = new ArrayList<>(observers);
        for (GarageObserver observer : copy) {
            observer.garageChanged();
        }
    }

    // New: move collection-wide operations out of the controller.
    public void gasAll(double amount) {
        for (Car car : cars) {
            car.gas(amount);
        }
        notifyObservers();
    }

    public void brakeAll(double amount) {
        for (Car car : cars) {
            car.brake(amount);
        }
        notifyObservers();
    }

    public void turnAllLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
        notifyObservers();
    }

    public void turnAllRight() {
        for (Car car : cars) {
            car.turnRight();
        }
        notifyObservers();
    }

    public void startAllCars() {
        for (Car car : cars) {
            car.startEngine();
        }
        notifyObservers();
    }

    public void stopAllCars() {
        for (Car car : cars) {
            car.stopEngine();
        }
        notifyObservers();
    }

    public void turboOn() {
        // The button is for Saab; Volvo does not have a turbo speed factor.
        for (Car car : cars) {
            if (car instanceof Saab95) {
                car.setTurboOn();
            }
        }
        notifyObservers();
    }

    public void turboOff() {
        for (Car car : cars) {
            if (car instanceof Saab95) {
                car.setTurboOff();
            }
        }
        notifyObservers();
    }

    // New: one simulation step. Update every car before notifying the view.
    public void updateCars() {
        for (Car car : cars) {
            car.move();
            car.collision(maxX, maxY);
        }
        notifyObservers();
    }
}
