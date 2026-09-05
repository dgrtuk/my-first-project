package Scanner;

import java.util.Scanner;

//import java.util.Scanner;
public class scannerdemo {
    public static void main(String[] args) {
        userinfo();

    }
    public static void userinfo(){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名");
        String username =sc.next();
        System.out.println(username);
        System.out.println("请输入年龄");
        int age =sc.nextInt();
        System.out.println(age);
    }
}
