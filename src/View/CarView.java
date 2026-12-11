package View;

import Controler.CarController;
import javax.swing.*;
import java.awt.*;

// VIEW: creates the window and sends button requests to the controller.
public class CarView extends JFrame {
    public static final int X = 800;
    public static final int Y = 800;
    public static final int DRAW_HEIGHT = Y - 240;

    private final CarController mainController;
    private final DrawPanel drawPanel;

    // Create the input and buttons. These objects do not move the cars.
    private final JSpinner gasSpinner;
    private final JButton gasButton = new JButton("Gas");
    private final JButton brakeButton = new JButton("Brake");
    private final JButton leftButton = new JButton("Turn left");
    private final JButton rightButton = new JButton("Turn right");
    private final JButton turboOnButton = new JButton("Saab turbo on");
    private final JButton turboOffButton = new JButton("Saab turbo off");
    private final JButton addCarButton = new JButton("Add car");
    private final JButton removeCarButton = new JButton("Remove car");
    private final JButton startButton = new JButton("Start all");
    private final JButton stopButton = new JButton("Stop all");

    public CarView(String title, CarController controller, DrawPanel drawPanel) {
        this.mainController = controller;
        this.drawPanel = drawPanel;
        // Initial value, minimum, maximum, step size.
        SpinnerNumberModel gasModel = new SpinnerNumberModel(50, 0, 100, 1);
        gasSpinner = new JSpinner(gasModel);

        // 1. Arrange the controls. 2. Connect their actions. 3. Show the window.
        createLayout(title);
        connectButtons();
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false); // Keep the model's movement area fixed.
        setVisible(true);
    }

    private void createLayout(String title) {
        setTitle(title);
        setLayout(new BorderLayout());
        add(drawPanel, BorderLayout.CENTER);

        // The spinner has its own row so it cannot squeeze the buttons.
        JPanel gasPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        gasPanel.add(new JLabel("Gas / brake amount (0-100):"));
        gasSpinner.setPreferredSize(new Dimension(75, 28));
        gasPanel.add(gasSpinner);

        // Ten equal-size buttons in two rows, with space between them.
        JPanel buttons = new JPanel(new GridLayout(2, 5, 6, 6));
        buttons.setPreferredSize(new Dimension(780, 80));
        buttons.add(startButton);
        buttons.add(stopButton);
        buttons.add(gasButton);
        buttons.add(brakeButton);
        buttons.add(addCarButton);
        buttons.add(leftButton);
        buttons.add(rightButton);
        buttons.add(turboOnButton);
        buttons.add(turboOffButton);
        buttons.add(removeCarButton);

        JPanel controls = new JPanel(new BorderLayout(0, 6));
        controls.setBorder(BorderFactory.createEmptyBorder(8, 10, 10, 10));
        controls.add(gasPanel, BorderLayout.NORTH);
        controls.add(buttons, BorderLayout.CENTER);
        add(controls, BorderLayout.SOUTH);
    }

    // Read the currently selected number only when a button needs it.
    private int getGasAmount() {
        return (int) gasSpinner.getValue();
    }

    private void connectButtons() {
        // Each listener runs only when its button is pressed.
        // The controller receives the request; this view does not change the model.
        gasButton.addActionListener(event -> {
            int amount = getGasAmount();
            mainController.gasPressed(amount);
        });
        brakeButton.addActionListener(event -> {
            int amount = getGasAmount();
            mainController.brake(amount);
        });
        leftButton.addActionListener(event -> {
            mainController.turnLeftPressed();
        });
        rightButton.addActionListener(event -> {
            mainController.turnRightPressed();
        });
        startButton.addActionListener(event -> {
            mainController.startAllCarsPressed();
        });
        stopButton.addActionListener(event -> {
            mainController.stopAllCarsPressed();
        });
        turboOnButton.addActionListener(event -> {
            mainController.turboOnPressed();
        });
        turboOffButton.addActionListener(event -> {
            mainController.tuboOffPressed();
        });
        addCarButton.addActionListener(event -> {
            mainController.addCarPressed();
        });
        removeCarButton.addActionListener(event -> {
            mainController.removeCarPressed();
        });
    }
}
