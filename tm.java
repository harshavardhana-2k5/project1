public class tm {
    public static void main(String[] args) 
    {
       int num=1248;
       int count=0;
       for(int temp=num;temp==0;temp=temp/10)
        {
            int rem=temp%10;
            if(num%rem==0)
            {
                count++;
            }
        }
        System.out.println(count);
    }
}

