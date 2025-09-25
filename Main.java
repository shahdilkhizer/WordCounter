
public class Main
{
	public static void main(String[] args) {
	    
        String line = "apple banana apple banana banana cat cat cat apple";
        line += " mango";
        line += " zombie ";
        
        WordCount wordcount = new WordCount(line);
        
        System.out.println(wordcount);
        
        
	}
}