public class BankDriver {

    public static void main(String[] args) {
        // Create BankAccount objects
        BankAccount acc1 = new BankAccount("ACC001", 5000.0, "25/12/2006");
        BankAccount acc2 = new BankAccount("ACC002", 20000.0, "14/02/1969");

        // Create Customer objects
        Customer cust1 = new Customer("CUST001", "Dexter Morgan", "bayharbourbutcher@gmail.com");
        Customer cust2 = new Customer("CUST002", "James Doakes", "doakesydoakes@gmail.com", acc2);

        // Assign account to cust1
        cust1.setAccount(acc1);

                //deposit $600 into account 1
                System.out.println("Before deposit: Account 1 Balance: $" + acc1.getBalance());
                acc1.deposit(600.0);
                System.out.println("After deposit:  Account 1 Balance: $" + acc1.getBalance());
                System.out.println();

                //deposit $400 into account 2
                System.out.println("Before deposit: Account 2 Balance: $" + acc2.getBalance());
                acc2.deposit(400.0);
                System.out.println("After deposit: Account 2 Balance: $" + acc2.getBalance());
                System.out.println();


                //withdraw $250 from account 1
                System.out.println("Withdraw $250 from Account 1: " + acc1.withdraw(250.0));
                System.out.println("Account 1 Balance after withdrawal: $" + acc1.getBalance());
                System.out.println();


                //withdraw $1000 from account 2
                System.out.println("Withdraw $100 from Account 2: " + acc2.withdraw(100.0));
                System.out.println("Account 2 Balance after withdrawal: $" + acc2.getBalance());
                System.out.println();








        //equals method
        BankAccount acc3 = new BankAccount("ACC001", 0.0, "2024-12-01");
        System.out.println("acc1.equals(acc3) (same account number): " + acc1.equals(acc3));
        System.out.println("acc1.equals(acc2) (different account number): " + acc1.equals(acc2));







        //display both accounts using tostring method
        System.out.println("\nCustomer Details:");
        System.out.println(cust1);
        System.out.println("Account: " + (cust1.hasAccount() ? cust1.getAccount().toString() : "No Account"));
        System.out.println("Total Balance: $" + cust1.getTotalBalance());

        System.out.println("\n" + cust2);
        System.out.println("Account: " + (cust2.hasAccount() ? cust2.getAccount().toString() : "No Account"));
        System.out.println("Total Balance: $" + cust2.getTotalBalance());
    }
}