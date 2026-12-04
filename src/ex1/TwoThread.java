package ex1;


public class TwoThread extends Thread {

    static void waitMs(long m) {
        System.out.println("Pause de " + m + " ms");

        try {
            Thread.sleep(m);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void run() {

        try {
            long startDelay = (long) (Math.random() * 1000);
            Thread.sleep(startDelay);

            for (int i = 1; i <= 10; i++) {

                System.out.println(
                    Thread.currentThread().getName() + " : " + i
                );

                long pause = (long) (Math.random() * 5000);
                Thread.sleep(pause);
            }

            System.out.println("*** "
                + Thread.currentThread().getName()
                + " a fini de compter jusqu'à 10");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(
                Thread.currentThread().getName() + " interrompu."
            );
        }
    }

    public static void main(String[] args) {

        int n = 3;

        if (args.length > 0) {
            try {
                n = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println(
                    "Paramètre invalide, utilisation de n=3 par défaut."
                );
            }
        }

        if (n < 1) n = 1;
        if (n > 10) n = 10;

        TwoThread[] threads = new TwoThread[n];

        for (int i = 0; i < n; i++) {

            threads[i] = new TwoThread();

            threads[i].setName("Thread-" + (i + 1));

            threads[i].start();
        }

        for (int i = 0; i < n; i++) {

            try {
                threads[i].join();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Main interrompu.");
                return;
            }
        }

        System.out.println("Tous les threads ont terminé.");
    }
}
