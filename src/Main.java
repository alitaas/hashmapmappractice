import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //1.Create & Put
        HashMap<String, Integer> students = new HashMap<>();
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);
        System.out.println(students);
        System.out.println("Size: " + students.size());

        //2.Get & ContainsKey
        System.out.println();
        if (students.containsKey("Aida")){
            System.out.println("Aida found. Score: " + students.get("Aida"));
        } else {
            System.out.println("Aida not found.");
        }

        if (students.containsKey("Mira")){
            System.out.println("MIra found. Score: " + students.get("Mira"));
        } else {
            System.out.println("Mira not found.");
        }

        //3.Update Existing Value
        System.out.println();
        int old = students.put("Dana", 80);
        System.out.println("Dana's old score was: " + old);
        System.out.println("New students map: " + students);

        //4. Remove by Key
        System.out.println();
        Integer removedazat = students.remove("Azat");
        if (removedazat != null){
            System.out.println("Azat was removed successfully.");
        } else {
            System.out.println("Azat wasn't found.");
        }

        Integer removednon = students.remove("NonExisting");
        if (removednon != null) {
            System.out.println("NonExisting was removed");
        } else {
            System.out.println("NonExisting wasn't found.");
        }

        System.out.println("Final map: " + students);

        //5. isEmpty & clear
        System.out.println();
        System.out.println("Is the map empty? " + students.isEmpty());
        students.clear();
        System.out.println("Map cleared.");
        System.out.println("Is the map empty now?" + students.isEmpty());

        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 80);

        System.out.println("Map after re-inserting: " + students);

        //6. getOrDefault
        System.out.println();
        int score;
        score = students.getOrDefault("Aida", -1);
        if (score == -1){
            System.out.println("Aida not found");
        } else {
            System.out.println("Aida's score: " + score);
        }

        score = students.getOrDefault("Mira", -1);
        if (score == -1) {
            System.out.println("Mira not found");
        } else {
            System.out.println("Mira's score: " + score);
        }

        score = students.getOrDefault("Azat", -1);
        if (score == -1) {
            System.out.println("Azat not found");
        } else {
            System.out.println("Azat's score: " + score);
        }

        //7. putIfAbsent
        System.out.println();
        Integer result = students.putIfAbsent("Aida", 90);
        if(result != null) {
            System.out.println("Aida already exists with score" + result + ". Value not changed.");
        }

        result = students.putIfAbsent("Mira", 88);
        if (result == null){
            System.out.println("Mira was not in the map. Added with score 88.");
        }

        System.out.println("Final students map: " + students);

        //8. replace
        System.out.println();
        boolean replaced = students.replace("Aida", 85, 86);
        if (replaced){
            System.out.println("Conditional replace: Aida's score updated to 86.");
        } else {
            System.out.println("Conditional replace failed: old value didn't match.");
        }

        Integer oldval = students.replace("Aida", 91);
        System.out.println("Unconditional replace: Aida's old score was " + oldval);

        oldval = students.replace("Mira", 88);
        if (oldval == null){
            System.out.println("Replace failed: Mira not found in the map.");
        }

        System.out.println("Final students map: " + students);

        //9. Iterate over keys, values, entries
        System.out.println();
        System.out.println("All keys: ");
        for(String key : students.keySet()){
            System.out.println(key);
        }

        System.out.println("\nAll values: ");
        for (Integer value : students.values()){
            System.out.println(value);
        }

        System.out.println("\nAll key-value pairs:");
        for(Map.Entry<String, Integer> entry : students.entrySet()){
            System.out.println(entry.getKey() + "->" + entry.getValue());
        }
        //10. Count how many have score > 80
        System.out.println();
        int count = 0;
        for(Integer score1 : students.values()){
            if (score1 >= 80){
                count++;
            }
        }
        System.out.println("Number of students with score >= 80: " + count);

        //11. Find max score and who has it
        System.out.println();
        int maxscore = Integer.MIN_VALUE;
        String topstud = "";
        for (Map.Entry<String, Integer> entry : students.entrySet()){
            if (entry.getValue() > maxscore){
                maxscore = entry.getValue();
                topstud = entry.getKey();
            } else if (entry.getValue() == maxscore) {
                topstud += ", " + entry.getKey();
            }
        }
        System.out.println("Highest score: " + maxscore);
        System.out.println("Student with highest score: " + topstud);

        //12. Word frequency counter
        System.out.println();
        String tt = "Java is fun and Java is powerful and fun";
        tt = tt.toLowerCase();
        String[] words = tt.split(" ");
        HashMap<String, Integer> worcount = new HashMap<>();
        for (String word : words){
            if (worcount.containsKey(word)){
                worcount.put(word, worcount.get(word) + 1);
            } else {
                worcount.put(word, 1);
            }
        }
        for (Map.Entry<String, Integer> entry : worcount.entrySet()){
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        //13. Character frequency (letters only)
        System.out.println();
        String ww = "Mississippi";
        HashMap<Character, Integer> missi = new HashMap<>();
        for (int i = 0; i < ww.length(); i++){
            char ch = ww.charAt(i);

            if (Character.isLetter(ch)){
                if (missi.containsKey(ch)){
                    missi.put(ch, missi.get(ch) + 1);
                } else {
                    missi.put(ch, 1);
                }
            }
        }

        System.out.println("Character frequencies: ");
        for(Map.Entry<Character, Integer> entry : missi.entrySet()){
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        char mostfreq = ' ';
        int maxcount = 0;

        for (Map.Entry<Character, Integer> entry : missi.entrySet()){
            if (entry.getValue() > maxcount){
                maxcount = entry.getValue();
                mostfreq = entry.getKey();
            }
        }

        System.out.println("Most frequent character: " + mostfreq);
        System.out.println("Appears: " + maxcount + " times.");

        //14. Group words by length
        System.out.println();
        String[] wor = {"hi", "book", "java", "loop", "sun", "map"};
        HashMap<Integer, ArrayList<String>> map = new HashMap<>();
        for (String wo : wor){
            int length = wo.length();
            map.computeIfAbsent(length, k -> new ArrayList<>()).add(wo);
        }

        for (Map.Entry<Integer, ArrayList<String>> entry : map.entrySet()){
            System.out.println("Length " + entry.getKey() + " : " + entry.getValue());
        }


        //15. First non-repeating character
        System.out.println();
        String txt = "swiss";
        HashMap<Character, Integer> map1 = new HashMap<>();
        for (int i = 0; i < txt.length(); i++){
            char chh = txt.charAt(i);
            map1.put(chh, map1.getOrDefault(chh, 0) + 1);
        }

        Character res = null;

        for (int i = 0; i<txt.length(); i++){
            char chhh = txt.charAt(i);
            if (map1.get(chhh) == 1){
                res = chhh;
                break;
            }
        }

        if (res != null){
            System.out.println("First non-replacing character: "+ res);
        } else {
            System.out.println("None");
        }

        //16. Two Sum (index map)
        System.out.println();
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        HashMap<Integer, Integer> map2 = new HashMap<>();

        for (int i = 0; i < nums.length; i++){
            int comp = target - nums[i];
            if (map2.containsKey(comp)){
                System.out.println("Indices: " + map2.get(comp) + " and " + i);
                break;
            }
            map2.put(nums[i], i);
        }

        System.out.println("No solution found");

        //17. Detect duplicates with map
        System.out.println();
        String[] items = {"apple", "banana", "apple", "orange", "banana", "kiwi"};
        HashMap<String, Integer> map3 = new HashMap<>();
        for (String item : items){
            map3.put(item, map3.getOrDefault(item, 0) + 1);
        }

        System.out.println("Unique items: ");
        for (Map.Entry<String, Integer> entry : map3.entrySet()){
            if(entry.getValue() == 1) {
                System.out.println(entry.getKey());
            }
        }

        System.out.println("\nDuplicated items: ");
        for (Map.Entry<String, Integer> entry : map3.entrySet()){
            if(entry.getValue() > 1){
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }

        //18. Equals & order-insensitivity
        System.out.println();
        HashMap<String, Integer> map4 = new HashMap<>();
        HashMap<String, Integer> map5 = new HashMap<>();

        map4.put("apple", 2);
        map4.put("banana", 3);
        map4.put("orange", 1);

        map5.put("orange", 1);
        map5.put("apple", 2);
        map5.put("banana", 3);

        System.out.println("map4 equals map5: " + map4.equals(map5));

        System.out.println("map4 hashCode: " + map4.hashCode());
        System.out.println("map5 hashCode: " + map5.hashCode());

        //19. Remove entries conditionality
        System.out.println();
        students.put("Azat", 55);
        students.put("Bek", 59);
        students.put("Lina", 88);

        System.out.println("Before removal: " + students);
        Iterator<Map.Entry<String, Integer>> iterator = students.entrySet().iterator();
        while (iterator.hasNext()){
            Map.Entry<String, Integer> entry = iterator.next();
            if(entry.getValue() < 60){
                iterator.remove();
            }
        }
        System.out.println("After removing scores < 60: " + students);

        //20. Merge scores
        System.out.println();
        HashMap<String, Integer> scores1 = new HashMap<>();
        scores1.put("Aida", 40);
        scores1.put("Azat", 35);
        scores1.put("Dana", 50);

        HashMap<String, Integer> scores2 = new HashMap<>();
        scores2.put("Azat", 10);
        scores2.put("Dana", 5);
        scores2.put("Mira", 45);

        for(Map.Entry<String, Integer> entry : scores2.entrySet()){
            scores1.merge(entry.getKey(), entry.getValue(), Integer::sum);
        }

        System.out.println("Final combined scores: " + scores1);

        //21. Invert a map
        System.out.println();
        HashMap<Integer, List<String>> invert = new HashMap<>();
        for (Map.Entry<String, Integer> entry : students.entrySet()){
            String stud = entry.getKey();
            Integer sc = entry.getValue();

            invert.computeIfAbsent(sc, k -> new ArrayList<>()).add(stud);
        }

        System.out.println("Original map: " + students);
        System.out.println("Inverted map (score -> students): " + invert);

        //22. Top K-frequent words
        System.out.println();
        String[] w = {"animal", "book", "cat", "kiwi", "book", "orange", "cat", "book"};

        HashMap<String, Integer> frq = new HashMap<>();
        for (String wd : w){
            frq.put(wd, frq.getOrDefault(wd, 0) + 1);
        }

        System.out.println("Frequency map: " + frq);
        String top1 = "";
        String top2 = "";
        int max1 = 0;
        int max2 = 0;

        for(Map.Entry<String, Integer> entry : frq.entrySet()){
            String wd = entry.getKey();
            int coun = entry.getValue();

            if (coun > max1){
                max2 = max1;
                top2 = top1;

                max1 = coun;
                top1 = wd;
            } else if (coun>max2){
                max2 = coun;
                top2 = wd;
            }
        }

        System.out.println("Top 1: " + top1 + " (" + max1 + ")");
        System.out.println("Top 2: " + top2 + " (" + max2 + ")");


    }
}