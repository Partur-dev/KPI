package dev.partur.task9;

import java.util.List;

public class Bank {
    /**
     * Блокує обидва рахунки завжди в одному порядку (за id), тому два зустрічні
     * перекази A→B і B→A не можуть захопити по одному замку й чекати один одного.
     *
     * @return false, якщо на рахунку {@code from} недостатньо коштів
     */
    public boolean transfer(Account from, Account to, int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("amount < 0");
        }
        if (from == to) {
            return true;
        }
        Account first = from.getId() < to.getId() ? from : to;
        Account second = first == from ? to : from;
        synchronized (first) {
            synchronized (second) {
                if (from.getBalance() < amount) {
                    return false;
                }
                from.withdraw(amount);
                to.deposit(amount);
                return true;
            }
        }
    }

    public long total(List<Account> accounts) {
        long sum = 0;
        for (Account account : accounts) {
            synchronized (account) {
                sum += account.getBalance();
            }
        }
        return sum;
    }
}
