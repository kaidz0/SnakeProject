import java.util.ArrayList;
import java.util.List;

public class FoodManager {
    private final List<FoodObserver> observers = new ArrayList<>();


    public void subscribe(FoodObserver observer) {
        observers.add(observer);
    }

    public void unsubscribe(FoodObserver observer) {
        observers.remove(observer);
    }

    public void notifyFoodEaten() {
        for (FoodObserver observer : observers) {
            observer.onFoodEaten();
        }
    }
}
