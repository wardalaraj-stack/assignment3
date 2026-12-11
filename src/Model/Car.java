package Model;

import java.awt.Color;

public abstract class Car implements Movable {
    protected int nrDoors;
    protected double enginePower;
    protected double currentSpeed;
    private Color color;
    protected String modelName;
    private boolean turboOn;
    protected double x;
    protected double y;
    // Direction 0 = up, 1 = right, 2 = down, 3 = left.
    protected int xy_direction_counter;

    public int getNrDoors() {
        return nrDoors;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public int getDirection() {
        return xy_direction_counter;
    }

    public String getModelName() {
        return modelName;
    }

    public double getEnginePower() {
        return enginePower;
    }

    public double getCurrentSpeed() {
        return currentSpeed;
    }

    public Color getColor() {
        return color;
    }
    protected void setColor(Color clr) {
        color = clr;
    }

    public void startEngine() {
        currentSpeed = 0.1;
    }

    public void stopEngine() {
        currentSpeed = 0;
    }

    public boolean getTurbo() {
        return turboOn;
    }

    public void setTurboOn() {
        turboOn = true;
    }

    public void setTurboOff() {
        turboOn = false;
    }
    protected abstract double speedFactor();

    public void uTurn() {
        turnRight();
        turnRight();
    }

    private void incrementSpeed(double amount) {
        if (amount > 0) {
            double factor = speedFactor();
            double increase = factor * amount;
            currentSpeed = currentSpeed + increase;
        }
        if (currentSpeed > enginePower) {
            currentSpeed = enginePower;
        }
    }

    private void decrementSpeed(double amount) {
        if (amount > 0) {
            double factor = speedFactor();
            double decrease = factor * amount;
            currentSpeed = currentSpeed - decrease;
        }
        if (currentSpeed < 0) {
            currentSpeed = 0;
        }
    }

    public void gas(double amount) {
        if (0 <= amount && amount <= 1) {
           incrementSpeed(amount);
        }
    }

    public void brake(double amount) {
        if (0 <= amount && amount <= 1) {
           decrementSpeed(amount);
        }
    }

    @Override
    public void move() {
        // Change just one coordinate for each direction.
        if (xy_direction_counter == 0) {
            y = y - currentSpeed;
        } else if (xy_direction_counter == 1) {
            x = x + currentSpeed;
        } else if (xy_direction_counter == 2) {
            y = y + currentSpeed;
        } else if (xy_direction_counter == 3) {
            x = x - currentSpeed;
        }
    }

    @Override
    public void turnLeft() {
        xy_direction_counter = xy_direction_counter - 1;
        if (xy_direction_counter < 0) {
           xy_direction_counter = 3;
        }
    }

    @Override
    public void turnRight() {
        xy_direction_counter = xy_direction_counter + 1;
        if (xy_direction_counter > 3) {
           xy_direction_counter = 0;
        }
    }

    // New: receive movement boundaries, not window or image details.
    // The model no longer needs to know the size of the GUI controls.
    public void collision(int maxX, int maxY) {
        // Check the direction before changing it, just like the previous version.
        boolean hitWall = false;
        if (x < 0 && xy_direction_counter == 3) {
            hitWall = true;
        }
        if (y < 0 && xy_direction_counter == 0) {
            hitWall = true;
        }
        if (x > maxX && xy_direction_counter == 1) {
            hitWall = true;
        }
        if (y > maxY && xy_direction_counter == 2) {
            hitWall = true;
        }

        // Keep both coordinates inside the allowed area.
        if (x < 0) {
            x = 0;
        }
        if (x > maxX) {
            x = maxX;
        }
        if (y < 0) {
            y = 0;
        }
        if (y > maxY) {
            y = maxY;
        }
        // Reverse once, even if a car is outside at a corner.
        if (hitWall) {
            uTurn();
        }
    }
}
