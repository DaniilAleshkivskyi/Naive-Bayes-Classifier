package models;

import java.util.ArrayList;
import java.util.List;

public record Observation(String label,
                          List<String> values) {

    @Override
    public String toString() {
        return String.join(", ", values);
    }
}
