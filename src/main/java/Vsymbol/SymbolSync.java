package Vsymbol;

public class SymbolSync {
    private static int state = 0;
    private static final Object lock = new Object();

    public static void main(String[] args) {
        new Thread(() -> printSymbol('|', 0)).start();
        new Thread(() -> printSymbol('\\', 1)).start();
        new Thread(() -> printSymbol('/', 2)).start();
    }

    private static void printSymbol(char sym, int turn) {
        for (int i = 0; i < 30; i++) {
            synchronized (lock) {
                while (state != turn) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }

                System.out.print(sym);

                state = (state + 1) % 3;

                if (state == 0) {
                    System.out.print(" ");
                }

                lock.notifyAll();
            }
        }
    }
}