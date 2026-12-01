import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Part1 {
    public static void main(String[] args) {
     List<String> puzzleInput = new ArrayList<>();
     ArrayList<Integer> numbers = new ArrayList<>();
     ArrayList<Integer> mostFrequentNumbers = new ArrayList<>();
     
     try {
        puzzleInput = Files.readAllLines(Paths.get("input.txt"));
     } catch (Exception e) {
        e.printStackTrace();
     }

     for (String str : puzzleInput) {
       numbers.add(Integer.valueOf(str));
     }
     //System.out.println(numbers);

   Map<Integer, Integer> frequencyMap = new HashMap<>();
   int mostFrequent = numbers.get(0);
   int maxCount = 0;

   for (int i = 0; i < 3; i++) {
       
    for (int num : numbers) {
        int count = frequencyMap.getOrDefault(num, 0) + 1;
        frequencyMap.put(num, count);
        
        if (count > maxCount) {
            maxCount = count;
            mostFrequent = num;
        }
    }
    //System.out.println(mostFrequent);
    mostFrequentNumbers.add(mostFrequent);
    numbers.removeAll(Collections.singletonList(mostFrequent));      

   }
   int sum = 1;
   for (int freqNum : mostFrequentNumbers ) {
      sum *= freqNum;
   }
   System.out.println(sum);
    }
}
