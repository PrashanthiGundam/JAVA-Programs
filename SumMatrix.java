//sum each row of the given matrix

class SumMatrix{
    public static void main(String[] args) {
        int[][] mat={{10,20,30},{30,40,50},{90,89,90}};
        for(int i=0;i>3;i++)
        {
            int sum=0;//if we write this outside of the loop then the sum is added to next sum
            for(int j=0;j<3;j++)
            {

               sum += mat[i][j];
            }
            System.out.println(sum);
        }
    }
}