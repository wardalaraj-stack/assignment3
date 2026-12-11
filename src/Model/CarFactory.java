package Model;

// Simple Factory: keep the concrete car constructors in one class.
public class CarFactory {
    // Keep the existing method for callers that use the default position.
    public Car addCar(int type) {
        return addCar(type, 0, 0);
    }

    // New: accept a starting position so added cars need not all overlap.
    public Car addCar(int type, double x, double y) {
        if (type == 0) {
            return new Saab95(x, y);
        }
        return new Volvo240(x, y);
    }
}
