public class BankTest {

    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        // Thread สำหรับฝากเงิน
       Thread Depositor = new Thread(new Runnable() {

        @Override
        public void run() {
            for (int i = 0; i < 10000; i++) {
                account.deposit(1);
            }
        }
        
       });

         // Thread สำหรับถอนเงิน
       Thread Withdrawer = new Thread(new Runnable() {

        @Override
        public void run() {
            for (int i = 0; i < 10000; i++) {
                account.withdraw(1);
            }
        }
        
       });

        // สร้าง Thread
        Thread d1 = new Thread(Depositor);
        Thread d2 = new Thread(Depositor);
        Thread w1 = new Thread(Withdrawer);
        Thread w2 = new Thread(Withdrawer);

       // เริ่มทำงาน
        d1.start();
        d2.start();
        w1.start();
        w2.start();

        // รอให้ทุกเทรดทำงานจนเสร็จ
        try {
            d1.join();
            d2.join();
            w1.join();
            w2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // แสดงยอดเงินสุดท้าย
        System.out.println("Final balance: " + account.getBalance());

    }

    
}