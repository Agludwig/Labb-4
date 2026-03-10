import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

/*
* This class represents the Controller part in the MVC pattern.
* It's responsibilities is to listen to the View and responds in a appropriate manner by
* modifying the model state and the updating the view.
*/

public class CarController implements CarFunctions {
    // member fields:

    // The delay (ms) corresponds to 20 updates a sec (hz)
    private final int delay = 50;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
    private Timer timer = new Timer(delay, new TimerListener());
    private SimulationEngine engine;

    public CarController(SimulationEngine engine) {
        this.engine = engine;
    }
    // The frame that represents this instance View of the MVC pattern
   
    // A list of cars, modify if needed
    ArrayList<Car> cars = new ArrayList<>();
    //static WorkShop<Volvo240> volvoWorkshop = new WorkShop<>(10,300,300);
    ArrayList<WorkShop<? extends Car>> workshops = new ArrayList<>();
    //methods:

    // OCP: collision behavior is pluggable without changing the controller logic
   
    
    /* Each step the TimerListener moves all the cars in the list and tells the
    * view to update its images. Change this method to your needs.
    * */
        private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
  
            engine.tick(2560, 1440);
        }
    }

    public SimulationEngine getEngine() { return engine; }
    public void start() { timer.start(); }
    
    // Method to unload a car from the workshop
    public void unloadCarFromWorkshop(WorkShop<? extends Collidable> workshop) {
        try {
            Collidable unloadedCar = workshop.unload();
            unloadedCar.setLoadedInWorkshop(false);
            System.out.println("Car unloaded from workshop");
        } catch (IllegalStateException e) {
            System.out.println("Workshop is empty: " + e.getMessage());
        }
    }
    
    // Calls the gas method for each car once
    public void gas(int amount) {
        double gas = ((double) amount) / 100;
        for (Car car : engine.getCars()) {
            car.gas(gas);
        }
    }
    public void brake(int amount) {
        double brake = ((double) amount) / 100;
        for (Car car : engine.getCars()) {
            car.brake(brake);
        }
    }
    public void startAllCars() {
    for (Car car : engine.getCars()) car.startEngine();
    }

    public void stopAllCars() {
    for (Car car : engine.getCars()) car.stopEngine();
    }

    public void setTurboOn() {
        for (Car car : engine.getCars()) {
            if (car instanceof Turboable turbo) {
                turbo.setTurboOn();
            }
        }
    }

    public void setTurboOff() {
        for (Car car : engine.getCars()) {
            if (car instanceof Turboable turbo) {
                turbo.setTurboOff();
            }
        }
    }
public void liftBed() {
    for (Car car : engine.getCars()) {
        if (car instanceof BedCanAdjust truck) {
            truck.setLoadAngle(0);;
        }
    }
}

public void lowerBed() {
    for (Car car : engine.getCars()) {
        if (car instanceof BedCanAdjust truck) {
            truck.setLoadAngle(70);;
        }
    }
}
@Override
public List<? extends Renderable> getRenderables() {
    return engine.getCars();
}

@Override
public List<WorkShop<? extends Car>> getWorkshops() {
    return engine.getWorkshops();
}

}
