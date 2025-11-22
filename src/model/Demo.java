package model;

import controller.Observerable;
import java.awt.HeadlessException;
import view.Helicopter;
import view.MainController;
import view.SubMarine;
import view.Tank;

/**
 *
 * @author PC
 */
public class Demo {

    public static void main(String[] args) {
        Observerable observerable = new Observerable();
        MainController controller = new MainController(observerable);
        observerable.addWindow(controller);
        controller.setVisible(true);
        
        observerable.addWindow(new Helicopter(observerable));
        observerable.addWindow(new Tank(observerable));
        observerable.addWindow(new SubMarine(observerable));
    }

}
