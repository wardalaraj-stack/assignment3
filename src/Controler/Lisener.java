import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

private final Runnable task;

private class TimerListener implements ActionListener {
    public void actionPerformed(ActionEvent e) {
        updateSimulation();
    }
}

void updateSimulation() {
    for (int i = 0; i < cars.size(); i++) {
        Car car = cars.get(i);
        car.move();
        collision(car);
        int x = (int) Math.round(car.getX());
        int y = (int) Math.round(car.getY());
        frame.drawPanel.moveit(i, x, y);
        // repaint() calls the paintComponent method of the panel
        frame.drawPanel.revalidate();
        frame.drawPanel.repaint();
    }
}
