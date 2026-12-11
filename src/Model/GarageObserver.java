package Model;

// Any object interested in garage changes can implement this interface.
// Garage knows this contract, not any specific screen.
public interface GarageObserver {
    void garageChanged();
}
