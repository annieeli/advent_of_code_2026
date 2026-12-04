package src;

import java.io.IOException;

import utils.GetInput;

import java.util.List;

import java.util.ArrayList;

public class Day3 {

    public static int part1(char[][] input) {

        int total = 0;
        
        for(int i = 0; i < input.length; i++){
            for(int j = 0; j < input.length; j++){
                if(input[i][j] != '#'){
                     continue;
                }

                for(int k = j+1; k < input.length; k++){
                    if(input[i][k] != '#'){
                       continue;
                    }

                    if(k-j+i < input.length && input[k-j+i][j] == '#' && input[k-j+i][k] == '#'){
                        total++;
                    }
                }
            }
        }

        return total;
    }
    public static int part2(char[][] input) {
        
        int total = 0;

        List<int[]> Trees = new ArrayList<>();
        for(int i = 0; i < input.length; i++){
            for(int j = 0; j < input.length; j++){
                if(input[i][j] != '#'){
                    continue;
                }
                
                Trees.add(new int[] {i, j});
            }
        }

        for(int[] tree1 : Trees){
            for(int[] tree2 : Trees){
                int tree1Row = tree1[0];
                int tree1Col = tree1[1];
                int tree2Row = tree2[0];
                int tree2Col = tree2[1];

                int rotatedRowDiff = tree2Col - tree1Col;
                int rotatedColDiff = tree2Row - tree1Row;

                if(rotatedRowDiff <= 0 || rotatedColDiff < 0){
                    continue;
                }

                boolean bottomLeft = false;
                boolean bottomRight = false;

                if(tree1Row + rotatedRowDiff < input.length && 
                    tree1Col - rotatedColDiff >= 0 && 
                    input[tree1Row + rotatedRowDiff][tree1Col - rotatedColDiff] == '#'){
                        bottomLeft = true;
                }


                if(tree2Row + rotatedRowDiff < input.length && 
                    tree2Col - rotatedColDiff >= 0 && 
                    input[tree2Row + rotatedRowDiff][tree2Col - rotatedColDiff] == '#'){
                        bottomRight = true;
                }

                if(bottomLeft && bottomRight){
                    total++;
                }
            }
        }

        return total;
    }
    public static void main(String[] arg) throws IOException {
        char[][] input = GetInput.get2dCharArray("3");

        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    }
}
