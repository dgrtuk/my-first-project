public class whiledemo {
    public static void main(String[] args) {
        mail();
        System.out.println("次数"+mail());

    }
    public static double mail(){
        double mitter=0.1;
        int i=0;
        while(mitter<8848860)
        {
            mitter=2*mitter;
            i++;
        }
        return i;
    }
}
