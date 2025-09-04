import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class WordFrequencyGame {
    public static final String ANY_SPACE_SEPERATOR = "\\s+";

    public String getResult(String inputStr){
        String[] words = inputStr.split(ANY_SPACE_SEPERATOR);
        if (words.length == 1) {
            return inputStr + " 1";
        } else {
            try {
                //split the input string with 1 to n pieces of spaces

                List<Input> frequencies = countFrequencies(words);

                frequencies.sort((w1, w2) -> w2.wordCount() - w1.wordCount());
                return composeOutput(frequencies);
            } catch (Exception e) {
                return "Calculate Error";
            }
        }
    }

    private String composeOutput(List<Input> frequencies) {
        return frequencies.stream()
                .map(w -> w.value() + " " + w.wordCount())
                .collect(java.util.stream.Collectors.joining("\n"));
    }

    private List<Input> countFrequencies(String[] words) {
        Map<String, Integer> freqMap = java.util.Arrays.stream(words)
                .collect(java.util.stream.Collectors.toMap(
                        word -> word,
                        word -> 1,
                        Integer::sum
                ));
        return freqMap.entrySet().stream()
                .map(e -> new Input(e.getKey(), e.getValue()))
                .collect(java.util.stream.Collectors.toList());
    }
}
