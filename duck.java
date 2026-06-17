public class duck {
    public static void main(String[] args) {
    
        String[] numbers = {"3205", "0123", "789"};

        for (String num : numbers) {
            if (num.charAt(0) == '0') {
                System.out.println(num + " is not a Duck Number");
            } 
            else if (num.contains("0")) {
                System.out.println(num + " 😂");
            } 
        }
    }
}