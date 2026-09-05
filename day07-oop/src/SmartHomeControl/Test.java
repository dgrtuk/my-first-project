package SmartHomeControl;

import java.util.Scanner;

public class Test {
    static void main(String[] args) {
        JD[]jds=new JD[4];
        jds[0]=new AC("美的空调",false);
        jds[1]=new Lamp("欧灯",false);
        jds[2]=new Washer("洗衣机",true);
        jds[3]=new TV("小米电视",true);
        Smartcontrol smartcontrol=Smartcontrol.getInstance();
        while (true) {
            smartcontrol.control(jds);
            System.out.println("请开始操作");
            Scanner sc = new Scanner(System.in);
            String number = sc.next();
            switch (number) {
                case "1":
                    smartcontrol.run(jds[0]);
                    break;
                case "2":
                    smartcontrol.run(jds[1]);
                    break;
                case "3":
                    smartcontrol.run(jds[2]);
                    break;
                case "4":
                    smartcontrol.run(jds[3]);
                    break;
                case "exit":
                    System.out.println("退出APP");
                    return;
                default:
                    System.out.println("输入错误");
            }
        }
    }

}
