package View;

import java.util.ArrayList;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel {
    // Just a single image, TODO: Generalize
    BufferedImage volvoImage;
    BufferedImage saabImage;
    int imageHeight = 60;
    int imageWidth = 100;
    // To keep track of a single car's position
    public static ArrayList<Point> carPointList = new ArrayList<Point>();
    public static ArrayList<String> carNames = new ArrayList<String>();
    ArrayList<BufferedImage> carImages = new ArrayList<BufferedImage>();


    // TODO: Make this general for all cars
    
    public void moveit(int i, int x, int y, int lenghtOfList, String carName) {
        if(lenghtOfList < carPointList.size()){
            carPointList.removeLast();
            carNames.removeLast();
        }
        else if(lenghtOfList > carPointList.size()){
            carPointList.add(new Point(x,y));
            carNames.add(carName);
        }
        else{
        carPointList.get(i).x = x;
        carPointList.get(i).y = y;
        }
    }

    // Initializes the panel and reads the images
    public DrawPanel(int x, int y) {
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
        // Print an error message in case file is not found with a try/catch block
        try {
            // You can remove the "pics" part if running outside of IntelliJ and
            // everything is in the same folder.
            // volvoImage = ImageIO.read(new File("Volvo240.jpg"));
            volvoImage = ImageIO.read(DrawPanel.class.getResourceAsStream("/pics/Volvo240.jpg"));
            saabImage = ImageIO.read(DrawPanel.class.getResourceAsStream("/pics/Saab95.jpg"));
        } catch (IOException ex)
        {
            ex.printStackTrace();
        }
    }

    // This method is called each time the panel updates/refreshes/repaints itself
    // TODO: Change to suit your needs.
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);       
        //g.drawImage(volvoImage, carPoint.x, carPoint.y, null); // see javadoc for more info on the parameters
        for(int i = 0; i < carPointList.size(); i++){
            if(carNames.get(i).equals("Saab95")){
                g.drawImage(saabImage, carPointList.get(i).x, carPointList.get(i).y, null);
                continue;
            }
            if(carNames.get(i).equals("Volvo240")){
                g.drawImage(volvoImage, carPointList.get(i).x, carPointList.get(i).y, null);
                continue;
            }
            if(carNames.size() == 0){
                g.drawImage(null, i, i, null);
            }
        }
        
    }
}
