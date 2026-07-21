package twoarr;


public class twoarrdemo2 {
    public static void main(String[] args) {
        students();

    }
    public static void students(){
        String name[][]={{"A","B","C"},{"D","E","F"},{"G","H","I","J"},{"K","l"}};
        for(int i=0;i<name.length;i++){
            for(int j=0;j<name[i].length;j++){
                System.out.print(name[i][j]);
            }
            System.out.println();
        }
        System.out.println("===============================");
        System.out.println("乱序");
        for(int i=0;i<name.length;i++){
            for(int j=0;j<name[i].length;j++){
                int k=(int)(Math.random()*name.length);
                int l=(int)(Math.random()*name[k].length);
                String temp=name[i][j];
                name[i][j]=name[k][l];
                name[k][l]=temp;
            }
        }
        for(int i=0;i<name.length;i++){
            for(int j=0;j<name[i].length;j++){
                System.out.print(name[i][j]);
            }
            System.out.println();
        }


    }
}
