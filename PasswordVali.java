class PasswordVali {
    public static void main(String[] args) {
        String s="Bits9999";
        int count=0;
        int len=s.length();
        for(int i=0;i<len;i++)
        {
            if(s.charAt(i)=='@' || s.charAt(i)=='#' || s.charAt(i)=='$' || s.charAt(i)=='%' || s.charAt(i)=='&')
            {
                count++;
            }
        }
        if(count>0)
        {
            System.out.println("Valid Password");
        }
        else
        {
            System.out.println("Invalid Password");
        }
    }
}