import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Part2 {

    public static int globalSquareCounter = 0;
    public static void main(String[] args) {
    String matrix[][] = readFileTo2DArray("input.txt");

     for (int y = 0; y < matrix.length; y++) {
        for (int x = 0; x < matrix[y].length; x++) {
            String currentPositon = matrix[y][x];
            if (currentPositon.equals("#")) {
                checkForSquare(matrix, y, x);
                checkForRotatedSquare(matrix, y, x);
            }
        }
     }
     System.out.println(globalSquareCounter);
    }

  
  
  
  
  
  
  
    public static String[][] readFileTo2DArray(String filePath) {
    List<String[]> list = new ArrayList<>();
    try (Scanner sc = new Scanner(new File(filePath))) {
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) {
                list.add(line.split("")); // Split by whitespace
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list.toArray(new String[0][]);
}

public static void checkForSquare(String matrix[][], int yStartingPoint, int xStartingPoint) {
    int localSquareCounter = 0;    
    for (int x = xStartingPoint + 1; x < matrix[yStartingPoint].length; x++) {
            if (matrix[yStartingPoint][x].equals("#")) {
                int distance = x - xStartingPoint;

                if (yStartingPoint + distance < matrix.length && matrix[yStartingPoint + distance][xStartingPoint].equals("#") && matrix[yStartingPoint + distance][x].equals("#")) {
                    localSquareCounter +=1;
                }
            }
            
        }
        globalSquareCounter += localSquareCounter;

}
public static void checkForRotatedSquare(String matrix[][], int yStartingPoint, int xStartingPoint) {
    int localSquareCounter = 0;
    for (int y = yStartingPoint + 1; y < matrix.length; y++) {
        for (int x = xStartingPoint + 1; x < matrix[y].length; x++) {
            int ychange = y - yStartingPoint;
            int xchange = x - xStartingPoint;

            int leftX = xStartingPoint - ychange;
            int leftY = yStartingPoint + xchange;

            int bottomX = x -ychange;
            int bottomY = y + xchange;

            if (leftX <0 || bottomY >= matrix.length) {
                continue;
                
            }
            if (matrix[y][x].equals("#") && matrix[leftY][leftX].equals("#") && matrix[bottomY][bottomX].equals("#")) {
                localSquareCounter += 1;

            }


        }

    }
    globalSquareCounter += localSquareCounter;
    localSquareCounter = 0;

}




}