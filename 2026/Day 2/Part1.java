import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Part1 {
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
        System.out.println(roboInstructions);

        
        
        for (String currentInstruction : roboInstructions) {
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

}    
