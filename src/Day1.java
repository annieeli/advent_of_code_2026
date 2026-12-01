// Identify the three most common IDs in the list, multiply together
// the three IDs which appear most often

package src;

import java.io.IOException;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.PriorityQueue;

import utils.GetInput;

public class Day1{
    public static int part1(List<Integer> input) {
        
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : input){
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = 
        new PriorityQueue<>((a,b) -> Integer.compare(b.getValue(), a.getValue()));
        
        minHeap.addAll(map.entrySet());

        int result = 1;
        for(int i = 0; i < 3; i++){
            result *= minHeap.poll().getKey();
        }
        
        return result;

    }

    public static int part2(List<Integer> input){

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : input){
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = 
        new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));
        
        minHeap.addAll(map.entrySet());

        int result = 1;
        for(int i = 0; i < 3; i++){
            result *= minHeap.poll().getKey();
        }
        
        return result;

    }
    public static void main(String[] arg) throws IOException {
        List<Integer> input = GetInput.getListAsInt("1");

        part1(input);
        part2(input);

        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    }
}
