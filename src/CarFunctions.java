import java.util.List;

public interface CarFunctions {
void gas(int amount);
void brake(int amount);
void startAllCars();
void stopAllCars();
void setTurboOn();
void setTurboOff();
void liftBed();
void lowerBed();

List<? extends Renderable> getRenderables();

List<WorkShop<? extends Car>> getWorkshops();
}
