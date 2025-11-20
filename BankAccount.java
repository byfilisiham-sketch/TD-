public class BankAccount {
    private String iban;
    private long balanceInCents;

    public BankAccount(String iban, long initialBalanceInCents) {
        if (iban == null || iban.isBlank()) {
            throw new IllegalArgumentException("IBAN invalide !");
        }
        if (initialBalanceInCents < 0) {
            throw new IllegalArgumentException("Solde initial négatif !");
        }
        this.iban = iban;
        this.balanceInCents = initialBalanceInCents;
    }

    public void deposit(long amountInCents) {
        if (amountInCents <= 0) {
            throw new IllegalArgumentException("Montant du dépôt invalide !");
        }
        this.balanceInCents += amountInCents;
    }

    public void withdraw(long amountInCents) {
        if (amountInCents <= 0) {
            throw new IllegalArgumentException("Montant du retrait invalide !");
        }
        if (amountInCents > balanceInCents) {
            throw new IllegalArgumentException("Solde insuffisant !");
        }
        this.balanceInCents -= amountInCents;
    }

    public long getBalanceInCents() {
        return balanceInCents;
    }

    public String getFormattedBalance() {
        long euros = balanceInCents / 100;
        long cents = balanceInCents % 100;
        return String.format("%d.%02d EUR", euros, cents);
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("FR76 1234 5678 9012 3456 7890 123", 10000); 
        System.out.println("Solde initial : " + account.getFormattedBalance());

        account.deposit(2500); 
        System.out.println("Après dépôt : " + account.getFormattedBalance());

        try {
            account.withdraw(5000); 
            System.out.println("Après retrait : " + account.getFormattedBalance());
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        try {
            account.withdraw(10000); 
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
