package pay;

public class Goldcard  extends card{
    public Goldcard(String carid,String name,String number,double money) {
        super(carid,name,number,money);
    }
    public Goldcard() {}
    @Override
    public void consume(double money) {
        if(money>getMoney()){
            System.out.println("余额不足");
            return;
        }
        System.out.println("您消费的金额是"+money);
        System.out.println("优惠后的金额是"+0.8*money);

        if(money>getMoney()){
        setMoney(getMoney()-0.8*money);
        if(money>=200){
            ticket();
        }
        else{
            System.out.println("消费不足200，无法免费洗车");
        }
    }
    }
    public void ticket(){
        System.out.println("赠送免费洗车票一张");
    }

}
