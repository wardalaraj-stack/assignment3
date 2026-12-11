package Controler;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

// New: turn the previously empty interface into a working timer component.
// This class only knows when to run a task, not how cars move or how they are drawn.
public class TimerListener implements ActionListener {
    private static final int DELAY = 50;
    private final Timer timer;
    // The controller supplies a task. This listener does not know Garage.
    private final Runnable update;

    public TimerListener(Runnable update) {
        // Save the task now; do not execute it until the timer fires.
        this.update = update;
        // Register this object as the listener of the Swing timer.
        timer = new Timer(DELAY, this);
    }

    public void startTimer() {
        timer.start();
    }

    public void stopTimer() {
        timer.stop();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // A Swing timer calls this method approximately every 50 ms.
        // Execute the saved task once for this timer event.
        update.run();
    }
}
