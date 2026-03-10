import java.util.List;

public class CarManager {

    private final SimulationEngine engine;
    private static final int MAX_CARS = 10;

    public CarManager(SimulationEngine engine) {
        this.engine = engine;
    }

    public void addRandomCar() {

        List<Car> cars = engine.getCars();

        if (cars.size() >= MAX_CARS)
            return;

        Car car = CarFactory.createRandom();

        car.setPosition(0, cars.size() * 100);

        cars.add(car);
    }

    public void addCar(String type) {

        List<Car> cars = engine.getCars();

        if (cars.size() >= MAX_CARS)
            return;

        Car car = CarFactory.create(type);

        car.setPosition(0, cars.size() * 100);

        cars.add(car);
    }

    public void removeCar() {

        List<Car> cars = engine.getCars();

        if (cars.isEmpty())
            return;

        cars.remove(cars.size() - 1);
    }
}
