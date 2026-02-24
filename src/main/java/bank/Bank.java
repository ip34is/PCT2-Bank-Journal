package bank;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Bank {
    public static final int NTEST = 10000;
    private final int[] accounts;
    private long ntransacts = 0;
    private final Lock bankLock = new ReentrantLock();

    public Bank(int n, int initialBalance) {
        accounts = new int[n];
        for (int i = 0; i < accounts.length; i++)
            accounts[i] = initialBalance;
    }

    public synchronized void transferSyncMethod(int from, int to, int amount) {
        processTransfer(from, to, amount);
    }

    public void transferSyncBlock(int from, int to, int amount) {
        synchronized (accounts) {
            processTransfer(from, to, amount);
        }
    }

    public void transferWithLock(int from, int to, int amount) {
        bankLock.lock();
        try {
            processTransfer(from, to, amount);
        } finally {
            bankLock.unlock();
        }
    }

    private void processTransfer(int from, int to, int amount) {
        if (accounts[from] < amount) return;
        accounts[from] -= amount;
        accounts[to] += amount;
        ntransacts++;
        if (ntransacts % NTEST == 0) test();
    }

    public void test() {
        int sum = 0;
        for (int balance : accounts) sum += balance;
        System.out.println("Transactions: " + ntransacts + " Sum: " + sum);
    }

    public int size() { return accounts.length; }
}