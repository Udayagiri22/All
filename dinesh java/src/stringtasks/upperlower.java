package stringtasks;
 
import java.util.Scanner;
 
public class upperlower {
 
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       String st = sc.nextLine();
    	
        String[] words = st.split(" ");
        StringBuilder result = new StringBuilder();
 
        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)))
                      .append(word.substring(1))
 
                      .append(" ");
            }
        }
        System.out.println(result.toString());
    }
}
 