package prime;

public class primedemo {
    static void main(String[] args) {
        int count=0;

        for(int isnumber=101;isnumber<=200;isnumber++) {

            if (isprime(isnumber)) {
                System.out.println(isnumber);
                count++;

            }
        }
        System.out.println("共有"+count+"个素数");

    }
    public static boolean isprime(int isnumber){
         for(int i=2;i<=Math.sqrt( isnumber);i++){
             if(isnumber%i==0){
                 return false;
             }
             }
         return true;
        }
    }

