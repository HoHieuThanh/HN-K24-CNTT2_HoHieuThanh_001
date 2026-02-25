
package Ex2;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    // Phần 1
    public static void countValue(){
        System.out.println("Phần 1");
        System.out.println("Nhập số phần tử:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Nhập các phần tử:");
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int[] counted = new int[n];
        int m = 0;
        for (int i = 0; i < n; i++) {
            int flag = 0;
            for (int cv: counted){
                if(arr[i] == cv){
                    flag = 1;
                    break;
                }
            }

            if (flag == 0){
                counted[m] = arr[i];
                m++;
                int count = 0;
                for (int v: arr){
                    if(arr[i] == v){
                        count++;
                    }
                }
                System.out.println("Số " + arr[i] + " xuất hiện " + count + " lần.");
            }
        }
    }

    // Phần 2
    public static void finDuplicate(){
        System.out.println("Phần 2");
        System.out.println("Nhập số phần tử:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Nhập các phần tử:");
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int maxCount = 1;
        int dupValue = -1;

        for (int i = 0; i < n; i++){
            int count = 0;
            for (int j = 0; j < n; j++){
                if(arr[i] == arr[j]){
                    count++;
                }
            }
            if(count > maxCount){

                maxCount = count;
                dupValue = arr[i];
            }
        }
        if(dupValue == -1){
            System.out.println("Không có phần tử lặp");
        }else{
            System.out.println(dupValue);
        }
    }


    public static void main(String[] args) {
        countValue();
        finDuplicate();
    }
}
