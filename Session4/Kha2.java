package Session4;
import java.util.Scanner;
import java.util.Random;
public class Kha2 {
    public static void main(String[] args){
        Scanner sn = new Scanner(System.in);
        int row, column;
        int[][] a;
        System.out.print("Nhập số hàng của mảng:");
        row = sn.nextInt();
        System.out.print("Nhập số cột của mảng:");
        column = sn.nextInt();
        a = new int[row][column];
        for(int i=0; i<a.length; i++){
            for(int j=0; j<a[i].length; j++){
                System.out.print("Phần tử a["+i+"]["+j+"]=");
                a[i][j] = sn.nextInt();
            }
        }
        System.out.println("Mảng 2 chiều vừa nhập:");
        for(int[] num: a){
            for(int numb: num){
                System.out.println(numb+"");
            }
        }
        //Tổng số lẻ và tổng số chẵn của mảng 2 chiều
        int le = 0;
        int chan = 0;
        for(int i=0; i<a.length; i++){
            for(int j=0; j<a[i].length; j++){
                if(a[i][j] % 2 == 0){
                    chan += a[i][j];
                }else{
                    le += a[i][j];
                }
            }
        }
        System.out.print("Tổng các số chẵn: "+chan +"\n");
        System.out.print("Tổng các số lẻ: "+le);
    }
}
