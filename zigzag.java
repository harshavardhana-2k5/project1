public class zigzag {
    public static void main(String[] args) 
    {
        String str="PAYPALISHIRING";
        int numofrows=4;
        int thread = 0;
        int strlen= str.length();
        int grid=(2*numofrows)-2; //6
        int col=numofrows-1;
        System.out.println(col);
        System.out.println(strlen);
        if(strlen%grid==0)
        {
            thread=strlen/grid;
        }       
        else
        {
            thread=strlen/grid+1;
        }
        System.out.println(thread);
    }
}