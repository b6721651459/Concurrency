
/**
 * คลาสที่มีสถานะภายในที่เปลี่ยนแปลงได้ (Mutable State)
 * ซึ่งจะถูกใช้ร่วมกันระหว่างหลายเทรด (Shared State)
 */
public class BankAccount {
    private int balance = 0;

    /**
     * ฝากเงิน
     * @param amount จำนวนเงินที่ฝาก
     */
    public synchronized void deposit(int amount) {

        balance += amount;
    }

    /**
     * ถอนเงิน
     * @param amount จำนวนเงินที่ถอน
     */
    public synchronized void withdraw(int amount) {
            
        balance -= amount;
    }

    /**
     * ยอดเงินคงเหลือ
     * @return ค่า balance
     */
    public int getBalance() {

        return balance;
    }

}