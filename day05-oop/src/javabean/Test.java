package javabean;

public class Test {
    public static void main(String[] args) {
        Student s1 = new Student("波妞",90,100);
        Student s2 = new Student();
        s2.setMath(100);
        s2.setName("波仔");
        s2.setChinese(95);
        System.out.println(s1.getMath());
        System.out.println(s1.getName());
        System.out.println(s1.getChinese());
        StudentOperate operate = new StudentOperate(s2);
       operate.allscore();
       operate.averagescore();

    }
}
