public class flowcontrol01 {
    static void main() {
        test();

    }
    public static void test(){
        boolean red= false;
        boolean yellow=false;
        boolean green=true;
        if(red){
            System.out.println("停止");
        }
        else if(yellow) {
            System.out.println("等一等");
        }
        else if(green) {
            System.out.println("通行");
        }
        else {
            System.out.println("故障");
        }
    }
}
