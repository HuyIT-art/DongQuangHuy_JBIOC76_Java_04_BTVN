package Session4;

import java.util.Scanner;

public class Gioi2 {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        int n;
        System.out.print("Người dùng nhập vào số phần tử mảng:");
        n = sn.nextInt();
        if (n == 0) {
            System.out.println("Mảng rỗng!");
            return;
        }
        int[] a = new int[n];
        System.out.println("Nhập phần tử mảng:");
        for (int i = 0; i < n; i++) {
            System.out.print("Phần tử " + (i + 1) + ":");
            a[i] = sn.nextInt();
        }

        int[] b = new int[n];

        int evenCount = 0;


        for (int i = 0; i < n; i++) {
            if (a[i] % 2 == 0) {
                evenCount++;
            }
        }

        int p = 0;
        int q = evenCount;

        for (int i = 0; i < n; i++) {
            if (a[i] % 2 == 0) {
                b[p++] = a[i];
            } else {
                b[q++] = a[i];
            }
        }
        System.out.println("Mảng sau khi sắp xếp:");
        for (int num : b) {
            System.out.print(num + " ");
        }
    }
}
