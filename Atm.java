class AtmDetails
{ 
        String card_type="debit";
        private static int pin=9090;
        int card_no=123456;
        int amount=5000; 

        public void setPin(int newpin){
            this.pin=newpin;
            System.out.println("Pin changes successfully");

        }
        public int getPin(){
            return this.pin;
        }
    }
    class Atm{
    public static void main(String[] args)
     {
        AtmDetails sb1=new AtmDetails();
        System.out.println(sb1.getPin());
        sb1.setPin(1010);
        System.out.println(sb1.getPin());
    }
}
