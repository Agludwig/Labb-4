public interface Collidable {
double getX();
double getY();
double getCurrentSpeed(); 
void decrementSpeed(double amount);
Direction getDirection();
void turnLeft();
void stopEngine();
void startEngine();
String getModelName();
boolean isLoadedInWorkshop();
void setLoadedInWorkshop(boolean loaded);
}
