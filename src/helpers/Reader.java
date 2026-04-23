package models;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.nio.file.Path;

public class Reader {
    private static Path path = Path.of("src/data/outGame.txt");
    public static String readFile(String newPath){
        if (newPath != null){
            path = Path.of(newPath);
        }
        File file = path.toFile();
        String content = "";
        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line = null;
            StringBuilder sb = new StringBuilder();
            while (reader.ready()){
                sb.append(reader.readLine());
                sb.append(System.lineSeparator());
            }
            content = sb.toString();
            System.out.println(content);
        }catch (Exception e){
            e.printStackTrace();
            System.exit(0);
        }
        return content;
    }
}
