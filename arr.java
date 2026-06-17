public class arr {
    public static void main(String[] args) {
        int[] box = new int[]{11,60,56,20,63,67,51,37,48,45,15};
        System.out.println("Even numbers in the array:");
        {
            for(int i=0;i < box.length; i++)
                {
                    if(box[i]%2 == 0)
                    {
                        System.out.print(box[i]+" ");
                    }

                }
                System.out.println("");

                System.out.println("Odd numbers in the array:");
                {
                    for(int i=0;i < box.length; i++)
                    {
                        if(box[i]%2!=0)
                        {
                            System.out.print(box[i]+" ");
                        }
                    }
                }
        }
    }
}
    
