import java.util.ArrayList;

/**
 * Class สำหรับการคิดฝากเงินและถอนเงินของBank
 */
public class BankAccount {
    private int Balance = 0;

    /**
     * Method สำหรับการฝากเงิน
     * 
     * @param amount จำนวนเงินที่จะฝาก
     */
    public synchronized void deposit(int amount) {
        for (int i = 0; i < amount; i++) {
            Balance++;
        }
    }

    /**
     * Method สำหรับการถอนเงิน
     * 
     * @param amount จำนวนเงินที่จะถอด
     */
    public synchronized void withdraw(int amount) {
        for (int i = 0; i < amount; i++) {
            if (Balance > 0) {
                Balance--;
            }
        }
    }

    /**
     * Method สำหรับการเรียกข้อมูลBalance
     * 
     * @return จำนวนเงินBalance
     */
    public int getBalance() {
        return Balance;
    }
}

/**
 * Class สำหรับการ Test ThreadของBankAccount
 */
class BankRunnable {

    public static void main(String[] args) {
        final BankAccount bankAccount = new BankAccount();
        final int PlusOrMinusPerThread = 10000;
        final int MinusThread = 3;
        final int PlusThread = 2;
        final int ExpectedBalance = 0;

        ArrayList<Thread> threads = new ArrayList<>();

        for (int i = 0; i < PlusThread; i++) {
            Thread t = new Thread(new Runnable() {
                @Override
                public void run() {
                    bankAccount.deposit(PlusOrMinusPerThread);
                }
            });
            threads.add(t);
            t.start();
        }
        for (int i = 0; i < MinusThread; i++) {
            Thread t = new Thread(new Runnable() {
                @Override
                public void run() {
                    bankAccount.withdraw(PlusOrMinusPerThread);
                }
            });
            threads.add(t);
            t.start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("ExpectedBalance : "+ ExpectedBalance);
        System.out.println("Actual Balance  : "+ bankAccount.getBalance());
        System.out.println("Difference      : "+ (ExpectedBalance-bankAccount.getBalance()));

    }

}
