package biaoge;

public class chengfabiao {
    static void main(String[] args) {
        cale();

    }
    public static void cale(){
        int result=0;
        for(int j=1;j<=9;j++){
            for(int i=1;i<=j;i++){
                result=j*i;
                System.out.print(j +"x"+ i+" = "+result+"\t");
            }
            System.out.println();
        }
    }
}
