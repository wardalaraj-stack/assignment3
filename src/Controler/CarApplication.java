package Controler;

import Model.CarFactory;
import Model.Garage;
import View.CarView;
import View.DrawPanel;
import javax.swing.SwingUtilities;

// APPLICATION: creates the objects and connects them in one place.
public class CarApplication {
    public static void main(String[] args) {
        // Swing windows must be created on Swing's event thread.
        SwingUtilities.invokeLater(() -> {
            startApplication();
        });
    }

    private static void startApplication() {
        // 1. Create the model with the allowed movement limits.
        int maxX = CarView.X - DrawPanel.IMAGE_WIDTH;
        int maxY = CarView.DRAW_HEIGHT - DrawPanel.IMAGE_HEIGHT;
        Garage garage = new Garage(new CarFactory(), maxX, maxY);

        // 2. Create the controller and the drawing panel.
        CarController controller = new CarController(garage);
        DrawPanel drawPanel = new DrawPanel(CarView.X, CarView.DRAW_HEIGHT, garage);

        // 3. Register the drawing panel as an observer of the model.
        // When Garage notifies observers, DrawPanel.garageChanged() asks Swing to redraw.
        garage.addObserver(drawPanel);

        // 4. Open the window and start the simulation timer.
        new CarView("CarSim 1.0", controller, drawPanel);
        controller.startTimer();
    }
}
