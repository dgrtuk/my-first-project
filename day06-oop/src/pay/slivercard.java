package pay;

public class slivercard extends card {
    public slivercard() {}
    public slivercard(String cardNo, String name, String cardType, int money) {
        super(cardNo, name, cardType, money);
    }
    @Override
    public void consume(double money) {
        if(money>getMoney()){
            System.out.println("余额不足");
            return;
        }
        System.out.println("您消费的金额是"+money);
        System.out.println("优惠后的金额是"+0.9*money);
        setMoney(getMoney()-0.9*money);
    }
}
