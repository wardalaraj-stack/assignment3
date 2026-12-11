package View;

import Model.Car;
import Model.Garage;
import Model.GarageObserver;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

// This panel displays the model's current cars. It never changes their state.
public class DrawPanel extends JPanel implements GarageObserver {
    public static final int IMAGE_WIDTH = 100;
    public static final int IMAGE_HEIGHT = 60;
    private final Garage garage;
    private final BufferedImage volvoImage;
    private final BufferedImage saabImage;

    public DrawPanel(int width, int height, Garage garage) {
        this.garage = garage;
        setDoubleBuffered(true);
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.green);
        volvoImage = loadImage("/pics/Volvo240.jpg");
        saabImage = loadImage("/pics/Saab95.jpg");
    }

    private BufferedImage loadImage(String path) {
        // New: handle missing resources without crashing the application.
        try (InputStream stream = DrawPanel.class.getResourceAsStream(path)) {
            if (stream == null) {
                System.err.println("Missing image: " + path);
                return null;
            }
            return ImageIO.read(stream);
        } catch (IOException e) {
            System.err.println("Could not load image: " + path);
            return null;
        }
    }

    // Observer: Garage calls this method when its state changes.
    @Override
    public void garageChanged() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // New: read the actual model list instead of keeping separate name/point lists.
        // Added cars appear and removed cars disappear on the next repaint.
        for (Car car : garage.getCars()) {
            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());
            BufferedImage image = null;
            if (car.getModelName().equals("Saab95")) {
                image = saabImage;
            } else if (car.getModelName().equals("Volvo240")) {
                image = volvoImage;
            }
            if (image != null) {
                g.drawImage(image, x, y, IMAGE_WIDTH, IMAGE_HEIGHT, null);
            } else {
                // A visible fallback is useful if an image file is missing.
                g.setColor(car.getColor());
                g.fillRect(x, y, IMAGE_WIDTH, IMAGE_HEIGHT);
                g.setColor(Color.WHITE);
                g.drawString(car.getModelName(), x + 5, y + 20);
            }
        }
    }
}
