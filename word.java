public class word {
    public static void main(String[] args) {
        String str = "THE QUICK BROWN FOX JUMPS OVER THE LAZY DOG.";
        System.out.println(str);
        int word = 0;
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i) == ' ')
            {
                word++;
            }
        }
        word = word + 1;
        System.out.println("Total number of words in the string is: " + word);
    }
    
}
