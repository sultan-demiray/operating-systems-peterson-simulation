import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PetersonExample {

    private static volatile boolean[] flag = new boolean[2];
    private static volatile int turn;

    private static volatile int cashRegister = 100;

    static class Cashier implements Runnable {

        private int id;
        private int other;

        public Cashier(int id) {
            this.id = id;
            this.other = 1 - id;
        }

        @Override
        public void run() {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
            for (int k = 0; k < 10; k++) {

                flag[id] = true;
                turn = other;

                int change = (id == 0)
                        ? -(5 + (int)(Math.random() * 10))
                        :  (10 + (int)(Math.random() * 10));

                int before = cashRegister;
                cashRegister += change;

                String timestamp = LocalDateTime.now().format(dtf);
                System.out.println("[" + timestamp + "] Cashier " + id + " ENTER CS | Iteration: " + (k+1));
                System.out.println("    Before: " + before);
                System.out.println("    Change: " + change);
                System.out.println("    After: " + cashRegister);
                System.out.println("[" + timestamp + "] Cashier " + id + " EXIT  CS | Iteration: " + (k+1));

                flag[id] = false;
            }
        }
    }

    public static void main(String[] args) throws Exception {

        Thread t0 = new Thread(new Cashier(0));
        Thread t1 = new Thread(new Cashier(1));

        t0.start();
        t1.start();

        t0.join();
        t1.join();

        System.out.println("Final cash register balance = " + cashRegister);
    }
}