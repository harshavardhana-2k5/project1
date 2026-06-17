public class fibo{
    public static void main(String[] args) {
        int fib_n1=0;
        int fib_n2=1;
        int num=15;
        for(int fib=2;fib<=num;fib=fib+1)
        {
            int sum=fib_n2+fib_n1;
            System.out.println("fib("+fib+")="+sum);
            fib_n1=fib_n2;
            fib_n2=sum;
        }
}
}