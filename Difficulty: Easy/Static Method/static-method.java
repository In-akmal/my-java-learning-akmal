class BankAccount {
    private int id;
    private int balance;
    static int totalDeposits = 0;

    BankAccount(int id) {
        this.id = id;
        this.balance = 0;
    }

    void deposit(int amount) {
        this.balance += amount;
        totalDeposits += amount;
    }

    int getBalance() {
        return this.balance;
    }

    static int getTotalDeposits() {
        return totalDeposits;
    }
}