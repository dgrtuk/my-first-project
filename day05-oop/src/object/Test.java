package object;

public class Test {
    static void main(String[] args) {
        star s1=new star();
        s1.name="胡桃";
        s1.age=18;
        s1.weight=55;
        s1.gender="女";
        s1.height=1.68;
        System.out.println(s1.name);
        System.out.println(s1.age+"岁");
        System.out.println(s1.weight+"kg");
        System.out.println(s1.gender);
        System.out.println(s1.height+"米");
    }
}
