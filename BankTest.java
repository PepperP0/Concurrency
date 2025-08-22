import java.util.ArrayList;

public class BankTest {
    public static void main(String[] args) {
        BankAccount a = new BankAccount(); 
        ArrayList<Thread> t = new ArrayList<>();
        int NUM_Desposit = 2 ; 
        int NUM_Withdraw = 2 ;
        int Value = 100;
        int Round = 10000;

        //สร้างคนฝากเงิน 
        for (int i = 0 ; i < NUM_Desposit; i++){
            Thread x = new Thread(new Deposit(a, Value, Round));
            t.add(x); 
        }
        //สร้างคนถอนเงิน 
        for (int i = 0; i < NUM_Withdraw; i++){
            Thread x = new Thread(new Withdrawer(a, Value, Round));
            t.add(x);
        }  
              //สั่งทำงาน 
        for(Thread thread : t){
            thread.start();
        }
        //ทำงานจนเสร็จ 
        try {
            for(Thread thread :t){
                thread.join();
            }
        } catch (Exception e) {
           System.out.println(e);
        }
        System.out.println("Epected balance: " +(NUM_Desposit-NUM_Withdraw)*Value*Round);
        System.out.println("Final balance: "+ a.getBalance());
    }
}
