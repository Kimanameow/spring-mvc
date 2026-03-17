package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {
    private final List<Car> cars = new ArrayList<>();

    public CarServiceImpl() {
        cars.add(new Car("BMW", "Yellow", 2000));
        cars.add(new Car("BMW", "Brown", 2001));
        cars.add(new Car("BMW", "Green", 2002));
        cars.add(new Car("BMW", "Blue", 2003));
        cars.add(new Car("BMW", "Dark", 2004));
    }

    @Override
    public List<Car> getCars(Integer count) {
        if (count == null || count > 5) {
            return cars;
        } else {
            return cars.subList(0, count);
        }
    }
}
