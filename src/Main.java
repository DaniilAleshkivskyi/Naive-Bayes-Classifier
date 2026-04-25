import helpers.*;
import models.Observation;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Observation> obs = Parser.parseObservations(Reader.readFile(null));
        //randomizing input
        Collections.shuffle(obs);
        //dividing inputs
        List<Observation> testData = obs.subList(0, 2);
        List<Observation> trainData = obs.subList(2, obs.size());


/*        obs.stream().forEach(observation -> {
            System.out.println(observation.label());
            System.out.println(String.join(",", observation.values()));
        });*/

        NaiveBayesClassifier nBC = new NaiveBayesClassifier(false,trainData);




        ArrayList<Integer> real = new ArrayList<>();
        ArrayList<Integer> predicted = new ArrayList<>();

        for (Observation observation : testData) {
            addToList(real,observation.label());
            String p = nBC.predict(observation);
            addToList(predicted,p);
            System.out.print("Expected answer : " + observation.label() + ", received answer : " + p + '\n');
        }
        System.out.println(EvaluationMetrics.measureAccuracy(real,predicted).info());

        Scanner scanner = new Scanner(System.in);
        System.out.println("Would you like to predict your observation? (y/n)");
        while (scanner.hasNextLine()) {
            String answer = scanner.nextLine();
            if (answer.equalsIgnoreCase("y")) {
                System.out.println("Write values 0 = [rainy, overcast, sunny], 1 = [mild, cool, hot], 2 = [normal, high], 3 = [TRUE, FALSE]");
                String uStr = scanner.nextLine();
                Observation uObs = new Observation("", Arrays.stream(uStr.split(" ")).toList());
                System.out.println("ANSW : " + nBC.predict(uObs));
                System.out.println("Would you like to predict your observation? (y/n)");
            }else if (answer.equalsIgnoreCase("n")) {
                break;
            }
        }
    }



    private static void addToList(List<Integer> list, String value) {
        if (value.equals("no")) {
            list.add(0);
        }else  {
            list.add(1);
        }
    }
}
