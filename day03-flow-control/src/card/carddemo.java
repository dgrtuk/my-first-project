package card;

public class carddemo {
    static void main(String[] args) {
        poker();
    }
    public static void poker(){
        String poker[]=new String[54];
        String type[]={"梅花","黑桃","方片","红桃"};
        String  number[]={"3","4","5","6","7","8","9","10","J","Q","k","A","2"};
        int index=0;
        for(int i=0;i<type.length;i++){
            for(int j=0;j<number.length;j++) {
                poker[index++] = type[i] + number[j];
            }
        }
        poker[index++]="大王";
        poker[index]="小王";
        System.out.println("新牌");
        for(int i=0;i<poker.length;i++) {
            System.out.print(poker[i] + "\t");

        }
        System.out.println();
        System.out.println("----------------");

        for(int j=0;j<poker.length;j++){
            int index1=(int)(Math.random()*poker.length);
            int index2=(int)(Math.random()*poker.length);
            String temp=poker[index1];
            poker[index1]=poker[index2];
            poker[index2]=temp;
        }
        System.out.println("洗牌");
        for(int i=0;i<poker.length;i++){
            System.out.print(poker[i]+"\t");
        }
    }
}
