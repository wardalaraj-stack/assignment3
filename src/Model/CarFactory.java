package Model;

import java.util.Random;

public class CarFactory {

    public Car addCar() {
        Random r = new Random();
        int x = r.nextInt(50000);

        if (x % 2 == 0){
            return new Saab95(r.nextInt(0, 700), r.nextInt(0, 500));            
        }            
        return new Volvo240(r.nextInt(0, 700), r.nextInt(0, 500));        
                
    }


}
