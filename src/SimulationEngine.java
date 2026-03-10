import java.util.ArrayList;
import java.util.List;

public class SimulationEngine {

    private final List<Car> cars = new ArrayList<>();
    private final List<WorkShop<? extends Car>> workshops = new ArrayList<>();
    private final GeneralCollisionBehavior collisionBehavior = new GeneralCollisionBehavior();
    


    public List<Car> getCars() {
        return cars;
    }

    public List<WorkShop<? extends Car>> getWorkshops() {
        return workshops;
    }

    public void tick(int worldWidth, int worldHeight) {
        for (Car car : cars) {

            if (willCollideWithWall(car, worldWidth, worldHeight)) {
                collisionBehavior.onWallCollision(car);
            }

            for (WorkShop<? extends Car> workshop : workshops) {
                if (willCollideWithWorkshop(car, workshop)) {
                    collisionBehavior.onWorkshopCollision(car, workshop);
                }
            }

            car.move();
            notifyObservers();
        }

   
        
    }

    private boolean willCollideWithWall(Car car, int worldWidth, int worldHeight) {
        double[] pos = {car.getX(), car.getY()};
        double[] dir = car.getDirection().toPosition();

        double nextX = pos[0] + dir[0] * car.getCurrentSpeed();
        double nextY = pos[1] + dir[1] * car.getCurrentSpeed();

        double margin = 100; 

        return nextX < 0
            || nextY < 0
            || nextX > (worldWidth - margin)
            || nextY > (worldHeight - margin);
    }

    private boolean willCollideWithWorkshop(Car car, WorkShop<? extends Car> workshop) {
        double[] carPos = {car.getX(), car.getY()};
        double workshopX = workshop.getXPosition();
        double workshopY = workshop.getYPosition();

        double collisionRadius = 100; 

        double distance = Math.sqrt(
            Math.pow(carPos[0] - workshopX, 2) +
            Math.pow(carPos[1] - workshopY, 2)
        );

        return distance < collisionRadius && !car.isLoadedInWorkshop();
    }
    private final List<SimulationObserver> observers = new ArrayList<>();

    public void addObserver(SimulationObserver obs) {
        if (obs != null && !observers.contains(obs)) observers.add(obs);
    }

    public void removeObserver(SimulationObserver obs) {
        observers.remove(obs);
    }

    private void notifyObservers() {
        for (SimulationObserver obs : observers) {
            obs.onSimulationUpdated();
        }
    }
}