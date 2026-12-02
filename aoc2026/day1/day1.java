package aoc2026.day1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Map.Entry;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;


public class day1 {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("aoc2026\\day1\\input.txt");
        Scanner scanner = new Scanner(file);
        HashMap<String, Integer> ids = new HashMap<>();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (ids.containsKey(line)) {
                ids.put(line, ids.get(line) + 1);
            }
            else{
                ids.put(line, 1);
            }
        }
        scanner.close();

        List<Entry<String,Integer>> list = new ArrayList<>(ids.entrySet());

        list.sort(Entry.comparingByValue());
        List<Entry<String,Integer>> reversedList = list.reversed();

        int result = 1;
        // multiply 3 highest
        for(int i = 0; i<3; i++){
            result*=Integer.parseInt(reversedList.get(i).getKey());
        }
        System.out.println("Part 1 Result: "+result);

        // Part 2- Multiply 3 lowest
        // good thing i have a leftover list in the original order
        int p2result = 1;
        // multiply 3 highest
        for(int i = 0; i<3; i++){
            p2result*=Integer.parseInt(list.get(i).getKey());
        }
        System.out.println("Part 2 Result: "+p2result);

    }
}