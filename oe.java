public class oe {
    public static void main(String[] args) 
    {
        int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
        System.out.print("Even numbers:");
        int countEven = 0;
        int countOdd = 0;

        for(int i=0;i < arr.length;i++)
        {
            for(int j=0;j < arr[i].length;j++)
            {
            if(arr[i][j]%2==0)
            {
                System.out.print(arr[i][j]+" ");
                countEven++;
            }
        
             }
        }
           System.out.println();
           System.out.println(countEven);

           
           System.out.print("Odd numbers");
           for(int i=0;i < arr.length;i++)
        {
            for(int j=0;j < arr[i].length;j++)
            {
            if(arr[i][j]%2!=0)
            {
                System.out.print(arr[i][j]+" ");
                countOdd++;
            }
        }
    }
    System.out.println(countOdd);
}
}
