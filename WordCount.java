/*
    Methods:
    1. wordCounter()
    2. removeNull()
    3. validateInput()
    4. sort()
    5. toString()
    
*/

public class WordCount{
    private String[] wordSet;
    private int[] wordCount;
    
    public WordCount(String line){
        
        wordCounter(line);
    }

    private void wordCounter(String line){
        // validate Input
        if(validateInput(line)){
            System.out.println("Line is Blank");
            return;
        }
        
        // Convert line into Sorted Array 
        String[] inputArray = sort(line);
        
        // Initialize both Word & Count Array
        String[] wordArr = new String[inputArray.length]; 
        int[] countArr = new int[inputArray.length]; 
        
        // Store 1st element for traverse on input Array
        String word = inputArray[0];
        wordArr[0] = inputArray[0];
        int index = 0;
        
        for(int i = 0; i < inputArray.length; i++){
            
            if(inputArray[i].equals(word)){
                countArr[index] += 1;
            }else{
                wordArr[++index] = inputArray[i];
                countArr[index] += 1;
                word = inputArray[i];
            }
        }
        // remove null
        removeNull(wordArr, countArr);
        
        // set instance varibales
        this.wordSet = wordArr;
        this.wordCount = countArr;
    }
    
    private void removeNull(String[] wordArr, int[] countArr){
        int i = 0;
        for(; i < wordArr.length; i++){
            if(wordArr[i] == null)
                break;
            else if(i + 1 == wordArr.length){
                return;
            }
        }
        String[] resultWordArr = new String[i + 1];
        int[] resultCountArr = new int[i + 1];
        
        for(int j = 0; j < i + 1; j++){
            resultWordArr[j] = wordArr[j];
            resultCountArr[j] = countArr[j];
        }
        wordArr = resultWordArr;
        countArr = resultCountArr;
    }
    
    private boolean validateInput(String line){
        return line.isEmpty() || line.isBlank();
    }
    
    public String[] sort(String line){
        String[] arr = line.split(" ");
        String temp = "";
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length - 1; j++){
                if(arr[j].compareTo(arr[j + 1]) > 0){
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }
    
 
    @Override
    public String toString(){
        String format = "";
        for(int i = 0; i < wordSet.length; i++){
            if(wordSet[i] != null)
                format += wordSet[i] + " = " + wordCount[i] + '\n';
        }
        return format;
    } 
   
}