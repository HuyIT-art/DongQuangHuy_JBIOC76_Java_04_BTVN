package Session4;
import java.util.Scanner;
public class Kha1 {
    public static void main(String[] args){
        Scanner sn = new Scanner(System.in);
        int n;
        System.out.println("Nhập kích thước mảng:");
        n = sn.nextInt();
        int[] a = new int[n];
        System.out.println("Nhập phần tử mảng: ");
        for(int i=0; i<n; i++){
            System.out.println("PHần tử thứ "+(i+1)+":");
            a[i] = sn.nextInt();
        }
        //Sắp xếp nổi bọt giảm dần
        for(int j=0; j<n-1; j++){
            for(int k=0; k<n-1-j; k++){
                if(a[k+1]>a[k]){
                    int temp = a[k+1];
                    a[k+1] = a[k];
                    a[k] = temp;
                }
            }
        }
        for(int num: a){
            System.out.println(num+ " ");
        }
    }
}
