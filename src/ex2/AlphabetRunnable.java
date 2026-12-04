package ex2;


public class AlphabetRunnable implements Runnable {

    @Override
    public void run() {

        for (char a = 'A'; a <= 'Z'; a++) {

            System.out.print(
                Thread.currentThread().getName() + ":" + a + " "
            );

            try {
                Thread.sleep(10);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println();
    }
}
