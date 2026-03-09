//Starting anagrams project
//I used an LLM (Gemini 3 Flash) to help me create the Strip function
import java.util.Arrays;
import java.util.*;
import java.io.*;

public class Anagrams{
  public static String Strip(String s, String junk){
    int start = 0;
        int end = s.length();
        // Move 'start' forward if the character is in the "junk" list
        while (start < end && junk.indexOf(s.charAt(start)) != -1) {
            start++;
        }
        // Move 'end' backward if the character is in the "junk" list
        while (end > start && junk.indexOf(s.charAt(end - 1)) != -1) {
            end--;
        }
        return s.substring(start, end);
    }
  public static void main(String[] args){
    HashMap<String, List<String>> D = new HashMap<>();
    String stripChars = "\\\",.;:_!—-?";
    try{
      
      Scanner scanner = new Scanner(new File("joyce1922_ulysses.text"));
      while (scanner.hasNext()){
        String word = scanner.next();
        word.toLowerCase();
        if (word.isEmpty())
          continue;
        
        char[] wordCharsArray = word.toCharArray();
        Arrays.sort(wordCharsArray);
        String key = new String(wordCharsArray);
        
        if (!D.containsKey(key)){
          List<String> list = new ArrayList<>();
          list.add(word);
          D.put(key, list);
        }
        else{
          D.get(key).add(word);
        }
        for (String k : D.keySet()){
          List<String> anagrams = D.get(k);
          System.out.println(k + " " + anagrams);}
      }
      scanner.close();
    }
      catch(FileNotFoundException e){
        System.out.print(e.getMessage());
      }
    }
  }
