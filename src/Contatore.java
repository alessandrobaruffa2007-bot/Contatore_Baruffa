public class Contatore implements Runnable {

    private static int count = 0;

    @Override
    public void run() {
        int i = 0;
        while (i < 5000) {
            incrementa();
            i++;
        }
    }

    public static synchronized void incrementa() {
        count++;
    }

    public static int getCount() {
        return count;
    }
}
