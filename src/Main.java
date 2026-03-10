public class Main {
    
    public static void main(String[] args) {
        CarRegistration.registerCars();
        
        SimulationEngine engine = new SimulationEngine();
        CarController controller = new CarController(engine);
        // build world (cars/workshops)
        WorkShop<Volvo240> volvoWorkshop = new WorkShop<>(10, 300, 300);
        controller.getEngine().getWorkshops().add(volvoWorkshop);

        controller.getEngine().getCars().add(CarFactory.create("Volvo240"));
        controller.getEngine().getCars().add(CarFactory.create("Saab95"));
        controller.getEngine().getCars().add(CarFactory.create("Scania"));
        

        for (int i = 0; i < controller.getEngine().getCars().size(); i++) {
            controller.getEngine().getCars().get(i).setPosition(0, i * 100);
        }

        CarView view = new CarView("CarSim 1.0", controller);
        CarManager manager = new CarManager(controller.getEngine());
        view.addCarButton.addActionListener(e -> manager.addRandomCar());

        view.removeCarButton.addActionListener(e -> manager.removeCar());
        // view subscribes (best) OR bootstrap subscribes (ok)
        controller.getEngine().addObserver(view.drawPanel);

        controller.start(); // starts timer
    }
}