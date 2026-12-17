public abstract class Account {
    protected long balance = 0;

    public long getBalance() {
        return balance;
    }

    public boolean add(long amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public abstract boolean pay(long amount);

    public boolean transfer(Account account, long amount) {
        if (account == null || amount <= 0) {
            return false;
        }
        if (!pay(amount)) {
            return false;
        }
        if (!account.add(amount)) {
            add(amount);
            return false;
        }
        return true;
    }
}