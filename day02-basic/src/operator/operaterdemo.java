package operator;

public class operaterdemo {
    static void main() {
        print(70);

    }
    public static void print(int score){
        String  result=score>60? "通过":"挂科";
        System.out.println(result);
    }
}
