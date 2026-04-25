import models.Observation;

import java.util.*;
import java.util.stream.Collectors;

public class NaiveBayesClassifier{
    public boolean applySmoothingAll;
    private List<Observation> trainDataset;
    Map<String, Double> priors;
    Map<String, Map<String, Double>> conditionals;



    public NaiveBayesClassifier(boolean applySmoothingAll, List<Observation> trainDataset){
        Map<String, Double> priors = new HashMap<>();
        Map<String, Map<String, Double>> conditionals = new HashMap<>();
        Map<String, Integer> classes = new HashMap<>();
        Map<String, Map<String, Integer>> counts = new HashMap<>();
        Map<Integer, Set<String>> featureValues = new HashMap<>();

        //yes/no division
        for (Observation observation : trainDataset) {
            classes.put(observation.label(), classes.getOrDefault(observation.label(),0) + 1);
        }
        //calculating global probability
        for (Map.Entry<String, Integer> entry : classes.entrySet()) {
            priors.put(entry.getKey(), (double)entry.getValue()/trainDataset.size());
        }


        for (Observation observation : trainDataset) {
            for (int i = 0; i < observation.values().size(); i++) {
                String key = i + ":" + observation.values().get(i);
                String label = observation.label();

                //filling in hashmap like {0:sunny={no=3, yes=2}, 0:rainy={no=1, yes=3}...
                counts.putIfAbsent(key, new HashMap<>());
                counts.get(key).put(label, counts.get(key).getOrDefault(label, 0) + 1);

                //filling in hashmap like 0=[rainy, overcast, sunny], 1=[mild, cool, hot], 2=[normal, high], 3=[TRUE, FALSE]
                featureValues.putIfAbsent(i, new HashSet<>());
                featureValues.get(i).add(observation.values().get(i));
            }
        }
        //System.out.println(featureValues);



        for (Map.Entry<String, Map<String, Integer>> entry : counts.entrySet()) {
            //taking column index 0,1,2...
            String featureKey = entry.getKey();
            int index = Integer.parseInt(featureKey.split(":")[0]);

            //going through every attribute like 0:sunny={no=3, yes=2} -> (sunny -> no, yes)
            for (String cls : classes.keySet()) {
                int count = entry.getValue().getOrDefault(cls, 0);
                int classTotal = classes.get(cls);
                int numUniqueValues = featureValues.get(index).size();

                double prob;
                //applying smoothing where needed
                if (applySmoothingAll) {
                    prob = Funcs.simpleSmoothing(count, classTotal, numUniqueValues);
                }else{
                    prob = (double) count / classTotal;
                    if (prob == 0.0){
                        prob = Funcs.simpleSmoothing(count,classTotal,numUniqueValues);
                    }
                }
                conditionals.putIfAbsent(featureKey, new HashMap<>());
                conditionals.get(featureKey).put(cls, prob);
            }
        }

        trainDataset = trainDataset;
        this.applySmoothingAll = applySmoothingAll;
        this.trainDataset = trainDataset;
        this.priors = priors;
        this.conditionals = conditionals;
    }

    public String predict(Observation input) {
        Map<String, Double> scores = priors.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        for (int i = 0; i < input.values().size(); i++) {
            String featureKey = i + ":" + input.values().get(i);
            for (String cls : priors.keySet()) {
                double condProb = conditionals.get(featureKey).get(cls);
                System.out.println(cls + "\t" + condProb);
                scores.put(cls, scores.get(cls) * condProb);
            }
        }

        System.out.println(scores);

        return Collections.max(scores.entrySet(), Map.Entry.comparingByValue()).getKey();
    }
}
