package Model;

public class CarFactory {

    public Car addCar(int r2) {
        
        if (r2 == 0){
            return new Saab95(0, 0);
        }            
        return new Volvo240(0, 0);        
                
    }

    public boolean removeCar(){    
        return true;
    }

}
