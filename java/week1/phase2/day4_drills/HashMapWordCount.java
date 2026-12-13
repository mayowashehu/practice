import java.util.HashMap;

public class HashMapWordCount {
    static  HashMap<String, Integer> wordCounts = new HashMap<>();

    static void countWord(String sentence){
           String [] words = sentence.split(" ");
           for(String word: words){
            if(!wordCounts.containsKey(word)){
              wordCounts.put(word, 1);
            }else{
               int value= wordCounts.get(word);
               wordCounts.put(word, value+1);
            }
           }
           System.out.println(wordCounts);
        
    }

    public static void main(String[] args){
        String sentence = "java is fun and java is powerful, java the king";
        countWord(sentence);
    }
}
