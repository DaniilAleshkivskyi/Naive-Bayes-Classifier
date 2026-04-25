package helpers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Divider {
    public static List<List<String>> divide(String string) {
        if (string == null || string.isEmpty()) {
            return new ArrayList<>();
        }

        List<List<String>> result = new ArrayList<>();
        String[] lines = string.split("\n");

        for (String line : lines) {
            String[] tokens = line.trim().split("\\s+");
            result.add(new ArrayList<>(Arrays.asList(tokens)));
        }
        System.out.println(result);

        return result;
    }
}