import java.util.*;
class SepEvenOdd{
    public static void main(String[] args) 
    {
        int[] arr={4,13,7,18,22,39,89,56};

        ArrayList<Integer> odd_List=new ArrayList<Integer>();
        ArrayList<Integer> even_List=new ArrayList<Integer>();

         for(int ele:arr) //er ->each and every element in array
         {
            if(ele%2==0)
            {
                even_List.add(ele);
            }
            else{
                odd_List.add(ele);
            }
        }
            System.out.println(even_List);
            System.out.println(odd_List);
         
    }
}