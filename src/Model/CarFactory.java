package Model;

import java.util.Random;

public class CarFactory {

    public Car addCar(int r2) {
        Random r = new Random();       
        if (r2 == 0){
            return new Saab95(r.nextInt(0, 700), r.nextInt(0, 500));
        }            
        return new Volvo240(r.nextInt(0, 700), r.nextInt(0, 500));        
                
    }


}
