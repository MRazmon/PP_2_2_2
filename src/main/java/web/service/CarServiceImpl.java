package web.service;

import web.model.Car;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private List<Car> cars;

    public CarServiceImpl() {
        cars = new ArrayList<>();
        cars.add(new Car("BMW", 5, "Black"));
        cars.add(new Car("Audi", 8, "White"));
        cars.add(new Car("Mercedes", 3, "Silver"));
        cars.add(new Car("Toyota", 2, "Red"));
        cars.add(new Car("Ford", 1, "Blue"));
    }

    @Override
    public List<Car> getCars(Integer count) {
        if (count == null || count >= cars.size()) {
            return cars;
        }
        return cars.subList(0, count);
    }
}
