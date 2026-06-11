public class Customer {

    //Attributes (all private)
        private String customerId;
        private String name;
        private String email;
        private BankAccount account;

        //Constructors
        public Customer(String customerId, String name, String email) {
            this.customerId = customerId;
            this.name = name;
            this.email = email;
            this.account = null;
        }

        public Customer(String customerId, String name, String email, BankAccount account) {
            this.customerId = customerId;
            this.name = name;
            this.email = email;
            this.account = account;
        }


        //Methods
        public String getCustomerId() {
            return customerId;
        }

        public String getName() {
            return name;
        }

        public String getEmail() {
            return email;
        }

        public BankAccount getAccount() {
            return account;
        }

        public void setAccount(BankAccount account) {
            this.account = account;
        }

        public boolean hasAccount() {
            return account != null;
        }

        public double getTotalBalance() {
            if (hasAccount()) {
                return account.getBalance();
            }
            return 0.0;
        }
        @Override
        public String toString() {
            return "Customer: " + name + " (" + customerId + "), Email: " + email;
        }
    }

