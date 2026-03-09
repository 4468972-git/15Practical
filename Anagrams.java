//Starting anagrams project
import java.util.Arrays;
import java.util.*;
import java.io.*;

public class Anagrams{
  public static void main(String[] args){
    HashMap<String, List<String>> anagrams = new HashMap<>();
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
