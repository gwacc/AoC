import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Part2 {
    public static void main(String[] args) {
        String puzzleInput = "";
        String currentPostion = "r";
        ArrayList<String> waypoints = new ArrayList<>(List.of("placeholderSoThatTheMathsWorks", "r", "o", "y", "g", "b", "v"));
        int totalMovementsCounter = 0;
        try {
            puzzleInput = Files.readString(Paths.get("input.txt"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        
        List<String> roboInstructions = Arrays.asList(puzzleInput.split(""));
        roboInstructions.replaceAll(s -> s.replaceAll("\\s", ""));
        
        List<String> improvedList = new ArrayList<>();
        addToImprovedList(roboInstructions, "r", improvedList);
        addToImprovedList(roboInstructions, "v", improvedList);
        addToImprovedList(roboInstructions, "b", improvedList);
        addToImprovedList(roboInstructions, "g", improvedList);
        addToImprovedList(roboInstructions, "y", improvedList);
        addToImprovedList(roboInstructions, "o", improvedList);
        System.out.println(improvedList);

        
        
        for (String currentInstruction : improvedList) {
            if (waypoints.indexOf(currentInstruction) == -1) {
                currentPostion = currentInstruction;
                continue;
            }
            int calc = waypoints.indexOf(currentInstruction) - waypoints.indexOf(currentPostion);

            if (calc == 0) {
                totalMovementsCounter += 6;
                currentPostion = currentInstruction;
            } else if (calc > 0) {
                totalMovementsCounter += calc;
                currentPostion = currentInstruction;
                } else {
                calc = calc + 6;
                totalMovementsCounter += calc;
                currentPostion = currentInstruction;
                }
            }
        

        System.out.println(totalMovementsCounter);





    }
    public static int countColors(List list, String colorLetter) {
        int counter = 0;
        for (int i = 0; i < list.size(); i++){
            if (list.get(i).equals(colorLetter)) {
                counter +=1;
            }
        }
        return counter;
    }

    public static void addToImprovedList(List originalList, String colorLetter, List newList) {
        int amountofcolor = countColors(originalList, colorLetter);
        for (int i = 0; i < amountofcolor; i++) {
            newList.add(colorLetter);
        }
    }

}    
