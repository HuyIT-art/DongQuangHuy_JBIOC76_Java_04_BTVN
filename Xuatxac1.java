package Session4;
import java.util.Scanner;
public class Xuatxac1 {
    public static void main(String[] args){
        Scanner sn = new Scanner(System.in);
        int n;
        do {
            System.out.println("Nhập số lượng thành viên lớp học");
            n = sn.nextInt();
            if(n<=0){
                System.out.println("Nhập lại:");
            }
        }while(n<=0);
        float[] a = new float[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Điểm cúa sinh viên "+(i+1)+":");
            a[i] = sn.nextFloat();
        }
        while(true) {
            System.out.println("--- QUẢN LÝ ĐIỂM SINH VIÊN ---");
            System.out.println("1. Xem tất cả điểm");
            System.out.println("2. Sắp xếp điểm");
            System.out.println("3. Tìm kiếm điểm");
            System.out.println("4. Thống kê điểm");
            System.out.println("5. Thoát");
            System.out.println("Lựa chọn của bạn:");
            int chon;
            do {
                 chon = sn.nextInt();
                if (chon < 1 || chon > 5) {
                    System.out.println("Nhập lại lựa chọn [1,5]: ");
                }
            } while (chon < 1 || chon > 5);
            if(chon == 1){
                System.out.println("Danh sách điểm:");
                for (int i = 0; i < n; i++) {
                    System.out.printf("Sinh viên %d: %f\n ",(i+1),a[i]);
                }
            }else if(chon == 2){
                System.out.println("Chọn cách sắp xếp:");
                System.out.println("1. Tăng dần");
                System.out.println("2. Giảm dần");
                int ch = sn.nextInt();
                if(ch == 1){
                    for (int i = 0; i < n-1; i++) {
                        for (int j = 0; j < n-1-i; j++) {
                            if(a[j+1]<a[j]){
                                float temp = a[j];
                                a[j] = a[j+1];
                                a[j+1] = temp;
                            }
                        }
                    }
                    System.out.println("Đã sắp xếp tăng dần");
                }else if(ch == 2){
                    for (int i = 0; i < n-1; i++) {
                        for (int j = 0; j < n-1-i; j++) {
                            if(a[j+1]>a[j]){
                                float temp = a[j];
                                a[j] = a[j+1];
                                a[j+1] = temp;
                            }
                        }
                    }
                    System.out.println("Đã sắp xếp giảm dần");
                }else{
                    System.out.println("Không có lựa chọn!");
                }
            }else if(chon == 3){
                System.out.println("Nhập điểm cần tìm:");
                float diem = sn.nextFloat();
                float thutu = 0;
                //Tìm kiếm tuyến tính:
                for (int i = 0; i < n; i++) {
                    if(a[i] == diem){
                        System.out.printf("Tìm kiếm tuyến tính: Tìm thấy tại vị trí %d\n",(i+1));
                        thutu++;
                    }
                }
                if(thutu == 0){
                    System.out.printf("Không tồn tại gía trị %d\n",diem);
                    return;
                }
                if(a[0] > a[n-1]){
                    int left = 0, right = n-1;
                    while(left <= right){
                        int mid = (left+right)/2;
                        if(a[mid] == diem){
                            System.out.printf("Tìm kiếm nhị phân (mảng giảm dần)");
                            break;
                        }
                        if(a[mid] > diem){
                            left = mid+1;
                        }else{
                            right = mid-1;
                        }
                    }
                }else{
                    int left = 0, right = n-1;
                    while(left <= right){
                        int mid = (left+right)/2;
                        if(a[mid] == diem){
                            System.out.printf("Tìm kiếm nhị phân (mảng tăng dần)");
                            break;
                        }
                        if(a[mid] > diem){
                            right = mid-1;
                        }else{
                            left = mid+1;
                        }
                    }
                }
            }else if(chon == 4){
                float average, sum=0, max = a[0], min = a[0], stt=0;

                for (int i = 0; i < n; i++) {
                    sum+=a[i];
                    if(a[i] >= 5){
                        stt++;
                    }
                    if(a[i] > max){
                        max = a[i];
                    }
                    if(a[i] < min){
                        min = a[i];
                    }
                }
                average = sum/n;
                System.out.printf("Điểm trung bình: %4f\n", average);
                System.out.printf("Điểm cao nhất: %4f\n", max);
                System.out.printf("Điểm thấp nhất: %4f\n", min);
                System.out.printf("Số sinh viên có điểm trên trung bình: %f\n", stt);

            }else{
                System.out.println("Thoát chương trình.");
                System.exit(0);
            }
        }
    }
}
