package Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Garage  {

    private List<Car> cars = new ArrayList<>();
    private final CarFactory carFactory;

    public Garage() {
        this(new CarFactory());
    }

    public Garage(CarFactory carFactory) {
        this.carFactory = carFactory;
    }

    public void addCar(int type) {
        if(cars.size()< 10)
        cars.add(carFactory.addCar(type));
        System.out.println(cars);
    }

    public void removeCar(){
        if(cars.size() > 0){
            cars.removeLast();
        }
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    }
