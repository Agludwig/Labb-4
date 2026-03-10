import java.util.*;
import java.util.function.Supplier;

public class CarFactory {

    private static final Map<String, Supplier<Car>> registry = new HashMap<>();
    private static final Random random = new Random();

    public static void register(String name, Supplier<Car> supplier){
        registry.put(name, supplier);
    }

    public static Car create(String type){

        Supplier<Car> supplier = registry.get(type);

        return supplier.get();
    }

    public static Car createRandom(){

        List<Supplier<Car>> values = new ArrayList<>(registry.values());

        return values.get(random.nextInt(values.size())).get();
    }

 
}