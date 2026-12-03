import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Part1 {

    public static int globalSquareCounter = 0;
    public static void main(String[] args) {
    String matrix[][] = readFileTo2DArray("input.txt");

     for (int y = 0; y < matrix.length; y++) {
        for (int x = 0; x < matrix[y].length; x++) {
            String currentPositon = matrix[y][x];
            if (currentPositon.equals("#")) {
                checkForSquare(matrix, y, x);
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




}