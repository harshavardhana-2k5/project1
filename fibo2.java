public class fibo2 {
    public static void main(String[] args) {
        int box_ball=15;
        int ball_1=1;
        int ball_2=2;
        int ball_3=3;
        for(int ball=4;ball<=box_ball;ball+=1)
        {
            int sum=ball_3+ball_1;
            System.out.println("ball ⚽️-"+ball+"="+sum+"ways");
            ball_1=ball_2;
            ball_2=ball_3;
            ball_3=sum;
        }
    }
    
}
