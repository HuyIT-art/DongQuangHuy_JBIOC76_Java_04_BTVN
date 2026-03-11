package Session4;

import java.util.Scanner;

public class Gioi1 {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        int n;
        do {
            System.out.print("Nhập số lượng phần tử của mảng");
            n = sn.nextInt();
            if (n <= 0) {
                System.out.print("Số phần tử > 0");
            }
        } while (n <= 0);
        int[] a = new int[n];
        System.out.println("Các phần tử của mảng:");
        for (int i = 0; i < n; i++) {
            System.out.print("Phần tử thứ " + (i + 1) + ":");
            a[i] = sn.nextInt();
        }
        //Sắp xếp giảm dần bằng thuật toán chọn
        for (int i = 0; i < n - 1; i++) {
            int max = i;
            for (int j = i + 1; j < n; j++) {
                if (a[j] > a[max]) {
                    max = j;
                }
            }
            int temp = a[i];
            a[i] = a[max];
            a[max] = temp;
        }
        System.out.println("Mảng sau khi sắp xếp giảm dần:");
        for (int num : a) {
            System.out.print(num + " ");
        }
        int key, j = 0;
        System.out.print("\n Nhập số cần tìm: ");
        key = sn.nextInt();
        //Tìm kiếm tuyến tính
        for (int i = 0; i < n; i++) {
            if (a[i] == key) {
                System.out.println("Tìm kiếm tuyến tính: Số " + key + " có tại vị trí " + (i + 1));
                j++;
                break;
            }
        }
        if (j == 0) {
            System.out.println("Tìm kiếm tuyến tính: Số " + key + " không tồn tại");
        }
        //Tìm kiếm nhị phân
        int left = 0, right = n - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (a[mid] == key) {
                System.out.println("Tìm kiếm nhị phân: Số " + key + " có trong mảng");
                break;
            }
            if (a[mid] < key) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
    }
}
