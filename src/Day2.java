package src;

import java.io.IOException;

import utils.GetInput;

public class Day2 {

    public static int mapChar(char c) {
        int digit = "oygbvr".indexOf(Character.toLowerCase(c)) + 1;
        if (digit == 0) {
            throw new IllegalArgumentException("Invalid character: " + c);
        }
        return digit;
    }

    public static int part1(String input) {

        int total = 0;
        char last_c = 'r';
        for(char c : input.toCharArray()){
            int current = mapChar(c);
            int last = mapChar(last_c);
            if(current - last > 0){
                total += current - last;
            }
            else{
                total += 6 + current - last;
            }

            last_c = c;
        }

        return total;
    }
    public static int part2(String input) {
        
        int total = 0;

        
        String furthestDistance = "rvbgyo";
        //freq of rvbgyo (in that order)
        int[] freq = new int[6];

        for (char c : input.toCharArray()){
            freq[furthestDistance.indexOf(c)]++;
        }

        int last = 0;
        for(int i = 0; i < 6; i++){
            if(freq[i] == 0){
                continue;
            }
            if(freq[i] > 1){
                total += (freq[i]-1)*6;
            }
            total += 6 - (i - last);
            last = i;
        }

        return total;
    }
    public static void main(String[] arg) throws IOException {
        String input = GetInput.getString("2");

        part1(input);
        part2(input);

        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    }
}
