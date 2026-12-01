import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

public class Part2 {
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

   Map<Integer, Integer> frequencyMap = new HashMap<>();
   int mostFrequent = numbers.get(0);
   int maxCount = 0;

   while (true) {
       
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
    if (numbers.size() == 0) {
        break;
    }
   
}
   ArrayList<Integer> noDuplicasts = new ArrayList<>(new LinkedHashSet<>(mostFrequentNumbers));
   System.out.println(noDuplicasts.get(noDuplicasts.size() -3) * noDuplicasts.get(noDuplicasts.size() - 2) * noDuplicasts.get(noDuplicasts.size() -1));
   



   //int sum = 1;
   //for (int freqNum : mostFrequentNumbers ) {
     // sum *= freqNum;
   //}
   //System.out.println(sum);
    }
}
