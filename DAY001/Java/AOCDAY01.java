import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class AOCDAY01 {

    public static void main(String[] args) throws IOException {
        Path inputPath = Path.of("input.txt");
        Map<String, Integer> freqMap = new HashMap<>();
        try (var lines = Files.lines(inputPath)) {
            lines.forEach(line -> {
                freqMap.merge(line, 1, (oldValue, newValue) -> oldValue + newValue);
            });
        }
        int []array = freqMap.entrySet()
            .stream()
            .sorted(Comparator.comparing(Map.Entry<String,Integer>::getValue).reversed())
            .limit(3)
            .map(Map.Entry::getKey)
            .mapToInt(Integer::parseInt)
            .toArray();
        int mult = Arrays.stream(array).reduce(1, (a,b) -> a * b);

        Path outpuPath = Path.of("output.txt");

        Files.writeString(outpuPath, Integer.toString(mult));
        
        // String []arrResult = new String[3];
        // for (int i = 0; i < 3; i++) {
        //     String toAdd = frequency_count(freqMap);
        //     arrResult[i] = toAdd;

        //     freqMap.remove(toAdd);
        // }

        // for (String i : arrResult){
        //     System.out.println(i);
        // }

        // freqMap.entrySet().stream().sorted().forEach(System.out::println);
    }

    public static String frequency_count(Map<String, Integer> freqMap) {
        String maxID = null;
        int maxFreq = 0;

        for (Map.Entry<String, Integer> entry : freqMap.entrySet()){
            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                maxID = entry.getKey();
            }
        }

        return maxID;
    }
}