package Model;

import java.awt.Color;

public class Saab95 extends Car {
    public Saab95(double x, double y) {
        nrDoors = 2;
        setColor(Color.red);
        enginePower = 125;
        setTurboOff();
        modelName = "Saab95";
        stopEngine();
        this.x = x;
        this.y = y;
        xy_direction_counter = 0;
    }

    @Override
    public double speedFactor() {
        double turboFactor = 1.0;
        if (getTurbo()) {
            turboFactor = 1.3;
        }
        double baseFactor = enginePower * 0.01;
        double finalFactor = baseFactor * turboFactor;
        return finalFactor;
    }
}
