import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //1 create&put
        System.out.println("1. Create&Put");
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Aida", 85);
        map.put("Azat", 92);
        map.put("Dana", 77);
        System.out.println("Map: " + map);
        System.out.println("Size: " + map.size());
        //2 get&contains key
        System.out.println("2. Get&Contains Key");
        System.out.println("\nGet Aida: " + map.get("Aida"));
        if (map.containsKey("Mira")) {
            System.out.println("Mira found: " + map.get("Mira"));
        } else {
            System.out.println("Mira not found");
        }
        //3 update existing value
        System.out.println("3. Update existing value");
        Integer oldValue = map.put("Dana", 80);
        System.out.println("\nOld Dana score: " + oldValue);
        System.out.println("New map: " + map);
        //4 remove by key
        System.out.println("4. Remove by key");
        map.remove("Azat");
        System.out.println("\nAfter removing Azat: " + map);
        boolean removed = map.remove("NonExisting") != null;
        System.out.println("NonExisting removed: " + removed);
        //5 isEmpty&clear
        System.out.println("5. isEmpty&Clear");
        System.out.println("\nIs empty before clear: " + map.isEmpty());
        map.clear();
        System.out.println("Is empty after clear: " + map.isEmpty());
        //re-insert
        map.put("Aida", 85);
        map.put("Dana", 80);
        //6 get or default
        System.out.println("6, Get or Default");
        System.out.println("\nMira score: " + map.getOrDefault("Mira", -1));
        System.out.println("Aida score: " + map.getOrDefault("Aida", -1));
        //7 put if absent
        System.out.println("7. putIfAbsent");
        map.putIfAbsent("Aida", 90);
        map.putIfAbsent("Mira", 88);
        System.out.println("\nAfter putIfAbsent: " + map);
        //8 replace
        System.out.println("8. Replace");
        map.replace("Aida", 85, 86);
        map.replace("Aida", 91);
        System.out.println("\nAfter replace: " + map);
        //9 iterate over keys, values, entries
        System.out.println("9. Iterate over keys, values, entries");
        System.out.println("Keys:");
        for (String key : map.keySet()) {
            System.out.println(key);
        }

        System.out.println("Values:");
        for (Integer value : map.values()) {
            System.out.println(value);
        }

        System.out.println("Entries:");
        for (Map.Entry<String,Integer> e : map.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
        //10 count how many have score >= 80
        System.out.println("Count how many have score >= 80");
        int count = 0;
        for (Integer v : map.values()) {
            if (v >= 80) count++;
        }
        System.out.println("Score >= 80 count: " + count);
        //11 find max score and who has it
        System.out.println("11. Find max score and who has it");
        int max = Integer.MIN_VALUE;
        String name = "";

        for (Map.Entry<String,Integer> e : map.entrySet()) {
            if (e.getValue() > max) {
                max = e.getValue();
                name = e.getKey();
            }
        }
        System.out.println("Max score: " + max + " by " + name);
        //12 Word Frequency
        System.out.println("12. Word Frequency");
        String text = "Java is fun and Java is powerful and fun";
        String[] words = text.toLowerCase().split(" ");

        HashMap<String,Integer> wordMap = new HashMap<>();
        for (String w : words) {
            wordMap.put(w, wordMap.getOrDefault(w, 0) + 1);
        }
        System.out.println(wordMap);
        //13 Character Frequency
        System.out.println("13. Character Frequency");
        String s = "Mississippi";
        HashMap<Character,Integer> charMap = new HashMap<>();

        for (char c : s.toCharArray()) {
            charMap.put(c, charMap.getOrDefault(c, 0) + 1);
        }
        System.out.println(charMap);
        //14 Group Words by Length
        System.out.println("14. Group Words by Length");
        String[] arr = {"hi","book","java","sun","loop","map"};
        HashMap<Integer, ArrayList<String>> lenMap = new HashMap<>();

        for (String word : arr) {
            lenMap.putIfAbsent(word.length(), new ArrayList<>());
            lenMap.get(word.length()).add(word);
        }
        System.out.println(lenMap);
        //15 First Non-Repeating Character
        System.out.println("15. First Non-Repeating Character");
        String t = "swiss";
        HashMap<Character,Integer> freq = new HashMap<>();

        for (char c : t.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        char first = '-';
        for (char c : t.toCharArray()) {
            if (freq.get(c) == 1) {
                first = c;
                break;
            }
        }
        System.out.println("First non repeating: " + first);
        //16 Two Sum
        System.out.println("16. Two Sum");
        int[] nums = {2,7,11,15};
        int target = 9;
        HashMap<Integer,Integer> numMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (numMap.containsKey(need)) {
                System.out.println("Indices: " + numMap.get(need) + ", " + i);
            }
            numMap.put(nums[i], i);
        }
        //17 Detect Duplicates
        System.out.println("17. Detect Duplicates");
        String[] fruits = {"apple","banana","apple","orange","banana","kiwi"};
        HashMap<String,Integer> fruitMap = new HashMap<>();

        for (String f : fruits) {
            fruitMap.put(f, fruitMap.getOrDefault(f, 0) + 1);
        }

        System.out.println("Unique:");
        for (String k : fruitMap.keySet()) {
            if (fruitMap.get(k) == 1) System.out.println(k);
        }

        System.out.println("Duplicates:");
        for (String k : fruitMap.keySet()) {
            if (fruitMap.get(k) > 1)
                System.out.println(k + " -> " + fruitMap.get(k));
        }
        //18 Equals & Order Insensitivity
        System.out.println("18. Equals & Order Insensitivity");
        HashMap<String,Integer> m1 = new HashMap<>();
        HashMap<String,Integer> m2 = new HashMap<>();

        m1.put("A",1);
        m1.put("B",2);

        m2.put("B",2);
        m2.put("A",1);

        System.out.println("Equals: " + m1.equals(m2));
        System.out.println("HashCodes: " + m1.hashCode() + " " + m2.hashCode());
        //19 Remove conditionally
        System.out.println("19. Remove conditionally");
        HashMap<String,Integer> scores = new HashMap<>();
        scores.put("Aida",40);
        scores.put("Azat",70);
        scores.put("Dana",50);

        Iterator<Map.Entry<String,Integer>> it = scores.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() < 60) it.remove();
        }
        System.out.println(scores);
        //20 Merge scores
        System.out.println("20. Merge scores");
        HashMap<String,Integer> s1 = new HashMap<>();
        s1.put("Aida",40);
        s1.put("Azat",35);
        s1.put("Dana",50);

        HashMap<String,Integer> s2 = new HashMap<>();
        s2.put("Azat",10);
        s2.put("Dana",5);
        s2.put("Mira",45);

        for (String k : s2.keySet()) {
            s1.merge(k, s2.get(k), Integer::sum);
        }
        System.out.println(s1);
        //21 Invert Map
        System.out.println("21. Invert Map");
        HashMap<String,Integer> st = new HashMap<>();
        st.put("Aida",85);
        st.put("Dana",85);
        st.put("Azat",90);

        HashMap<Integer, ArrayList<String>> inv = new HashMap<>();

        for (Map.Entry<String,Integer> e : st.entrySet()) {
            inv.computeIfAbsent(e.getValue(), k -> new ArrayList<>()).add(e.getKey());
        }
        System.out.println(inv);
        //22 Top K Frequent Words
        System.out.println("22. Top K Frequent Words");
        ArrayList<Map.Entry<String,Integer>> list =
                new ArrayList<>(wordMap.entrySet());

        list.sort((a,b) -> b.getValue() - a.getValue());

        System.out.println("Top 2 words:");
        for (int i = 0; i < Math.min(2, list.size()); i++) {
            System.out.println(list.get(i));
        }
    }
}