public class bin {
    public static void main(String[] args) {
        int dec=24;
        int bin=0;
        int power=1;
        while(dec>0)
        {
            bin=bin+(power*(dec%2));
            power=power*10;
            dec=dec/2;
        }
        System.out.println(bin);
        System.out.println(dec);
        System.out.println(power);
    }
}
