public class Main {
    public static void main(String[] args) {
        SimpleAccount simple = new SimpleAccount();
        System.out.println(simple.add(1000));
        System.out.println(simple.pay(300));
        System.out.println(simple.getBalance());
        System.out.println(simple.pay(800));
        System.out.println(simple.getBalance());

        CreditAccount credit = new CreditAccount(500);
        System.out.println(credit.pay(300));
        System.out.println(credit.getBalance());
        System.out.println(credit.pay(300));
        System.out.println(credit.add(500));
        System.out.println(credit.add(300));
        System.out.println(credit.getBalance());

        SimpleAccount a = new SimpleAccount();
        a.add(500);
        CreditAccount b = new CreditAccount(100);
        System.out.println(a.transfer(b, 200));
        System.out.println(a.getBalance());
        System.out.println(b.getBalance());
        System.out.println(b.transfer(a, 100));
    }
}