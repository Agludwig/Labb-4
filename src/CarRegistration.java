public class CarRegistration {

    public static void registerCars(){

        CarFactory.register("Volvo240", Volvo240::new);
        CarFactory.register("Saab95", Saab95::new);
        CarFactory.register("Scania", Scania::new);
    }
}