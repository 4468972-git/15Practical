//Starting anagrams project
//I used an LLM (Gemini 3 Flash) to help me create the Strip function
import java.util.Arrays;
import java.util.*;
import java.io.*;

public class Anagrams{
  public static String Strip(String str, String junk){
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
    try{
            Scanner scanner = new Scanner(new File("joyce1922_ulysses.text"));
            while (scanner.hasNext()){
                String word = scanner.next();
            }
      catch(FileIOException e){
        System.out.print(e.getMessege());
      }
  }
}
