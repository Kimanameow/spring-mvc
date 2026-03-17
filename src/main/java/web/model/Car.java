package web.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Car {
    private String model;
    private String colour;
    private int year;

    @Override
    public String toString() {
        return model + " " + colour + " " + year;
    }
}
