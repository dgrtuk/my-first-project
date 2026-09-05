package pay;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
    Goldcard Goldcard = new Goldcard("京A88888","笑面人","18888888888",10000);
    slivercard slivercard = new slivercard("沪A88888","胡桃","16888888888",5000);
    payment(Goldcard);//静态方法内部只能直接调用静态方法或通过对象调用实例方法；
            // 实例方法内部可直接调用实例和静态方法
    }
    public static void payment(card card) {
        System.out.println("请刷卡");
        System.out.println("请输入消费金额");
        Scanner sc = new Scanner(System.in);
        double amount = sc.nextDouble();
        card.consume(amount);


    }
}
