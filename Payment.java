abstract class Bank{
    abstract void payment(double amount);

}
class googlepay extends Bank{
    @Override
    void payment(double amount){
        System.out.println("Googlepay"+amount);
    }
}

class paytm extends Bank{
    @Override
    void payment(double amount){
        System.out.println("paytm "+amount);
    }
}

class debitcard extends Bank{
    @Override
    void payment(double amount){
        System.out.println("debitcard"+amount);
    }
}
public class Payment{
    public static void main(String[] args){
        Bank b;
        b=new googlepay();
        b.payment(1000);
        b=new paytm();
        b.payment(20000);
        b=new debitcard();
        b.payment(100000);

    }
    
}

