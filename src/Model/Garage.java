package Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Garage  {

    private final List<Car> cars = new ArrayList<>();
    private final CarFactory carFactory;

    public Garage() {
        this(new CarFactory());
    }

    public Garage(CarFactory carFactory) {
        this.carFactory = carFactory;
    }

    public Car addCar(int type) {
        Car car = carFactory.addCar(type);
        cars.add(car);
        return car;
    }

    public boolean removeCar(){
        return true;
    }

    public boolean removeCar(Car car) {
        if (!cars.contains(car) || !removeCar()) {
            return false;
        }
        return cars.remove(car);
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    }
