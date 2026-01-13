package Question5;

public class Premiumorder extends Order{
    public Premiumorder(int orderid, String customername, double amount){
        super(orderid, customername, amount);
        
        
    }
    
    @Override
    public double calculatefinalamount(){
        return super.calculatefinalamount();
        
        
        
    }
}
