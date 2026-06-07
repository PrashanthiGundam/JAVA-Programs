class SumDigString{
    public static void main(String[] args) {
        String s="a1s2c5d8";
        char[] ch=s.toCharArray();
        int sum=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9')
            {
              sum+=(int)s.charAt(i)-48;//sum+=(int)s.charAt(i);
            }
        }
        System.out.println(sum);
    }
}