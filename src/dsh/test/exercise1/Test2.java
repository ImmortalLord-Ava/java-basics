package dsh.test.exercise1;

public class Test2 {

    class Account {
        private static int count;/*
        private int id;
        private double balance;

        public Account() {
            this(0.0);
        }

        public Account(double balance) {
            this.id = ++count;
            this.balance = balance;
        }

        public int getId()            { return id; }
        public double getBalance()    { return balance; }
        public void deposit(double m) { balance += m; }

        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Account)) return false;
            Account other = (Account) obj;
            return this.id == other.id;
        }
    }

    class CreditAccount extends Account {
        private double limit;

        public CreditAccount(double limit) {
            super(0.0);
            this.limit = limit;
        }

        public CreditAccount() {
            this(1000.0);
        }

        public double getLimit() { return limit; }
    }

    public class T4 {

        public static void main(String[] args) {

            Account a1 = new Account();
            Account a2 = new Account(50);
            CreditAccount c1 = new CreditAccount();

            System.out.println("① a1.getId()        = " + a1.getId());
            System.out.println("② a2.getId()        = " + a2.getId());
            System.out.println("③ c1.getId()        = " + c1.getId());

            Account x = new Account(10);
            Account y = new Account(10);

            System.out.println("④ x == y            = " + (x == y));
            System.out.println("⑤ x.equals(y)       = " + x.equals(y));

            Account p = x;
            System.out.println("⑥ p.equals(x)       = " + p.equals(x));

            System.out.println("⑦ x.equals(\"abc\")   = " + x.equals("abc"));
            System.out.println("⑧ x.equals(null)    = " + x.equals(null));

            Object o = new CreditAccount();
            System.out.println("⑨ o instanceof Account       = " + (o instanceof Account));
            System.out.println("⑩ o instanceof CreditAccount = " + (o instanceof CreditAccount));

            CreditAccount cc = (CreditAccount) o;
            System.out.println("⑪ (CreditAccount) o = 正常, limit = " + cc.getLimit());

            try {
                CreditAccount bad = (CreditAccount) x;
                System.out.println("⑫ (CreditAccount) x = 正常");
            } catch (Exception e) {
                System.out.println("⑫ (CreditAccount) x = 崩了：" + e.getClass().getSimpleName());
            }

            Account m = new Account(10);
            Account n = new Account(10);
            System.out.println("追问B对照组: m.getBalance() == n.getBalance() -> "
                    + (m.getBalance() == n.getBalance()));
        }
    }
}
