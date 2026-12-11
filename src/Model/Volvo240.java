package Model;

import java.awt.Color;

public class Volvo240 extends Car {
    public final static double trimFactor = 1.25;

    public Volvo240(double x, double y) {
        nrDoors = 4;
        setColor(Color.black);
        enginePower = 100;
        modelName = "Volvo240";
        stopEngine();
        this.x = x;
        this.y = y;
        xy_direction_counter = 0;
    }

    @Override
    public double speedFactor() {
        double baseFactor = enginePower * 0.01;
        double finalFactor = baseFactor * trimFactor;
        return finalFactor;
    }
}
