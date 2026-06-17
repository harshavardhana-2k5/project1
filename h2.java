public class h2 {
    public static void main(String[] args)
    {
        double a = 30;
        double b = 20;
        char ch = '/';
        if (ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '%')
            if (ch == '+')
            {
            System.out.println("Addition:"+a+"+"+b+"="+(a + b));
            }
            else if (ch == '-')
            {
                System.out.println("Subtraction:"+a+"-"+b+"="+(a - b));
            }
            else if (ch == '*')
            {
                System.out.println("Multiplication:"+a+"*"+b+"="+(a * b));
            }
            else if (ch == '/')
            {
                System.out.println("Division:"+a+"/"+b+"="+(a / b));
            }
            else if (ch == '%')
            {
                System.out.println("Modulus:"+a+"%"+b+"="+(a % b));
            }
    }
    
}

