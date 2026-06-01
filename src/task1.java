import java.io.*;
import java.util.*;

class WordInfo {
    int frequency;
    HashSet<Integer> lineNumbers;

    public WordInfo() {
        frequency = 0;
        lineNumbers = new HashSet<>();
    }
}

public class task1 {
    public static void main(String[] args) throws Exception {
        HashMap<String, WordInfo> dictionary = new HashMap<>();

        BufferedReader br = new BufferedReader(new FileReader("document.txt"));

        String line;
        int lineNo = 1;

        while ((line = br.readLine()) != null) {
            line = line.toLowerCase();
            line = line.replaceAll("[^a-zA-Z ]", "");

            String[] words = line.split("\\s+");

            for (String word : words) {
                if (word.isEmpty())
                    continue;

                if (dictionary.containsKey(word)) {
                    WordInfo info = dictionary.get(word);
                    info.frequency++;
                    info.lineNumbers.add(lineNo);
                } else {
                    WordInfo info = new WordInfo();
                    info.frequency = 1;
                    info.lineNumbers.add(lineNo);
                    dictionary.put(word, info);
                }
            }

            lineNo++;
        }

        br.close();

        for (Map.Entry<String, WordInfo> entry : dictionary.entrySet()) {
            System.out.println(
                    entry.getKey() +
                            " -> Frequency: " +
                            entry.getValue().frequency +
                            ", Lines: " +
                            entry.getValue().lineNumbers
            );
        }
    }
}