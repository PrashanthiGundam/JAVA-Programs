class StringVow{
    public static void main(String[] args) {
        String s ="bitscollege";
        int count=0;

        int len=s.length();
        for(int i=len-1;i>=0;i--)
        {
            if(s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i)=='i'||s.charAt(i)=='o' ||s.charAt(i)=='u')
            {
               count++;
            }
       
        }
         System.out.println("vowel count is:"+count);
    }
}