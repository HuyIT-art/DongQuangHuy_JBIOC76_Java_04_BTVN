package Session4;
import java.util.Scanner;
public class Xuatxac2 {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        int n;
        do{
            System.out.println("Nhập số lượng nhân viên");
            n = sn.nextInt();
            if(n<=0){
                System.out.println("Nhập lại");
            }
        }while(n<=0);
        float[] a = new float[n];
        for (int i = 0; i < n; i++) {
            System.out.printf("Nhập lương nhân viên %d\n", (i+1));
            a[i] = sn.nextFloat();
        }
        while(true){
            System.out.println("--- QUẢN LÝ LƯƠNG NHÂN VIÊN ---");
            System.out.println("1. Xem danh sách lương");
            System.out.println("2. Sắp xếp lương");
            System.out.println("3. Tìm kiếm lương");
            System.out.println("4. Thống kê lương");
            System.out.println("5. Thoát");
            int chon;
            do{
                System.out.println("Lựa chọn của bạn");
                chon = sn.nextInt();
                if(chon < 1 || chon > 5){
                    System.out.println("Nhập lại:");
                }
            }while(chon < 1 || chon > 5);
            if(chon == 1){
                System.out.println("Danh sách lương nhân viên:");
                for (int i = 0; i < n; i++) {
                    System.out.printf("Nhân viên %d %1f\n", (i+1), a[i]);
                }
            }else if(chon == 2) {
                int ch;
                System.out.println("Chọn cách sắp xếp:");
                System.out.println("1. Tăng dần");
                System.out.println("2. Giảm dần");
                ch = sn.nextInt();
                if (ch == 1) {
                    //Sắp xếp chọn tăng dần:
                    for (int i = 0; i < n - 1; i++) {
                        int min = i;
                        for (int j = i + 1; j < n; j++) {
                            if (a[j] < a[min]) {
                                min = j;
                            }
                        }
                        float temp = a[i];
                        a[i] = a[min];
                        a[min] = temp;
                    }
                    System.out.println("Đã sắp xếp lương tăng dần.");
                } else {
                    for (int i = 0; i < n - 1; i++) {
                        int max = i;
                        for (int j = i + 1; j < n; j++) {
                            if (a[j] > a[max]) {
                                max = j;
                            }
                        }
                        float temp = a[i];
                        a[i] = a[max];
                        a[max] = temp;
                    }
                    System.out.println("Đã sắp xếp lương giảm dần.");
                }
            }else if(chon == 3){
                float salary, s = 0;
                System.out.print("Nhập lương cần tìm: ");
                salary = sn.nextFloat();
                //Linear Search
                for (int i = 0; i < n; i++) {
                    if(a[i] == salary){
                        System.out.println("Linear Search: Có lương trong danh sách");
                        s++;
                    }
                }
                //Binary Search
                int left = 0, right = n-1;
                while(left <= right){
                    int mid = (left + right)/2;
                    if(a[mid] == salary){
                        s++;
                        System.out.println("Binary Search(Tăng dần): Có lương trong danh sách");
                        break;
                    }
                    if(a[mid] > salary){
                        right = mid - 1;
                    }else{
                        left = mid +1;
                    }
                }
                if(s == 0){
                    System.out.println("Không tìm thấy");
                }
            }else if(chon == 4){
                int max = 0, min = 0, stt = 0, s = 0;
                float average, sum = 0;
                for (int i = 0; i < n; i++) {
                    sum += a[i];
                    stt ++;
                    if(a[i] > a[max]){
                        max = i;
                    }
                    if(a[i] < a[min]){
                        min = i;
                    }
                }
                average = sum/stt;
                for (int i = 0; i < n; i++) {
                    if(a[i] > average){
                        s++;
                    }
                }
                System.out.printf("Tổng lương %1f\n", sum);
                System.out.printf("Lương trung bình %15f\n", average);
                System.out.printf("Lương cao nhât %1f\n", a[max]);
                System.out.printf("Lương thấp nhât %1f\n", a[min]);
                System.out.printf("Số nhân viên có lương trên trung bình %d\n", s);
            }else if(chon == 5){
                System.out.println("Thoát chương trình.");
                System.exit(0);
            }
        }

    }
}
