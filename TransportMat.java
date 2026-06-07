class TransportMat{
    public static void main(String[] args) {
        int[][] mat={{10,20,30},{30,40,50},{90,89,90}};
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                System.out.print(mat[j][i]+" ");
            }
            System.out.println();
        }
    }
}