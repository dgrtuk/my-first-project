public class methoddemo {
    static void main() {
        //double div=div1(10,100);
        //System.out.println(div);
        div1(10,20);

    }
        public static void div1(double a,double b){
            if(b==0) {
                System.out.println("除数不为零");
                return;
            }
           // return a/b;
           System.out.println(a/b);

        }
}
