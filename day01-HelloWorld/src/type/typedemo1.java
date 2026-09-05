package type;

public class typedemo1 {
    static void main() {
       int result= cale((byte)10,(byte)20);
        System.out.println(result);

    }
    public static int cale(byte a,byte b){
        return a+b;//默认byte，char,short 自动转为int
    }
}
