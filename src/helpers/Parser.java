package helpers;

import models.Observation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Parser {
    public static ArrayList<Observation> parseObservations(String raw){
        ArrayList<Observation> observations = new ArrayList<>();

        String[] linesWithNames = raw.split("\n");
        String[] lines = new String[linesWithNames.length - 1];

        for (int i = 1; i <= lines.length; i++){
            lines[i-1] = linesWithNames[i];
        }

        for (String line : lines) {
            String[] tokens = line.trim().split("\\s+");
            List<String> tokensList = new ArrayList<>(Arrays.asList(tokens));
            observations.add(new Observation(tokensList.removeLast(), tokensList));
        }

        return observations;
    }
}
