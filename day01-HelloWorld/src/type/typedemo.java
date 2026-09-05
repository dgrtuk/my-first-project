package type;

public class typedemo {
    public static void main(String[] args) {
        int a=10;
        byte b=(byte) a;//强制转换
        print(b);
        int c=10000;//数据溢出
        byte d=(byte) c;
        print1(d);
    }
        public static void print(byte a){
        System.out.println(a);
    }
        public static void print1(byte f){
        System.out.println(f);
        }


}
