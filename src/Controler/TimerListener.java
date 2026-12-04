package Controler;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public interface TimerListener extends ActionListener {

    default void actionPerformed(ActionEvent e) {

    }
}

