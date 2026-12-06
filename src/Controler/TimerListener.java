package Controler;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public interface TimerListener extends ActionListener {

    final int delay = 50;

    // Start timer
    // change name to changeObserver
    // read bottons clickt
    // read time passing
    // read car list changes
    //
    //listners :
    // car control
    // tell the listners thatan action has been preformed and they should update
    //

    //TODO code the time starter somhow.
    public void startTimer();
    public void stopTimer();



    default void actionPerformed(ActionEvent e) {

    // tell listners to updated each delay




    }
}

