import java.util.HashMap;
import java.util.Map;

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
    }
}