public class size {
    public static void main(String[] args) {
        int box[][] = {{1,2,3},{4,5,6,7,8},{1,2,3,4}};
        int count=0;
        for(int i=0;i < box.length;i=i+1)
        {
            for(int j=0;j < box[i].length;j++)
            {
                System.out.println(box[i][j]+" ");
                count++;
            }
            System.out.println();
        }
        System.out.println("count"+count);
    }
}    
