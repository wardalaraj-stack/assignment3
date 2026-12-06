import Controler.CarController;
import Model.Garage;
import View.CarView;

void main() {
    // Instance of this class
    CarController cc = new CarController(new Garage());


    // Start a new view and send a reference to the controller
    cc.frame = new CarView("CarSim 1.0", cc);
    cc.startTimer();
}