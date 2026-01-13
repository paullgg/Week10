package Question5;

public class OrderApp{
    public static void main(String args[]){
        //for normal orders;;;
        Normalorder no = new Normalorder(121, "Epstein", 4700);
        
        System.out.println("----Total Orders----");
        System.out.println(no);
        System.out.println("Fianl Amount: " + no.calculatefinalamount());
        
        //for Premium orders;;
        
        System.out.println();
        Premiumorder po = new Premiumorder(111, "Bill Gates", 134000);
        
        System.out.println(po);
        System.out.println("Final Amount: " + po.calculatefinalamount());
        
        System.out.println("----Done----");
        
        
        
    }
}
