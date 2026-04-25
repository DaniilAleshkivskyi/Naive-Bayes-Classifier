package helpers;

import java.util.List;

public class Printer {
    public static void print(List<List<String>> lists) {
        int rowCount = lists.get(0).size();

        for (int j = 0; j < rowCount; j++) {
            StringBuilder rowString = new StringBuilder();
            for (int i = 0; i < lists.size(); i++) {
                rowString.append(lists.get(i).get(j)).append(" ");
            }
            System.out.println(rowString.toString().trim());
        }
    }
}
