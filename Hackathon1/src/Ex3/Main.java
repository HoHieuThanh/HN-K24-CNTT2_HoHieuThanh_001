package Ex3;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static boolean isChild(int[] arr1, int[] arr2){
        int n = arr1.length;
        int m = arr2.length;
        int indexA = 0;
        for(int i = 0 ; i < m ; i++){
            boolean found = false;
            for(int j = indexA ; j < n ; j++){
                if(arr2[i] == arr1[j]){

                    found = true;
                    indexA = j + 1;
                    break;
                }
            }
            if(!found){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        System.out.println("Nhap so phan tu mang A:");
        int n = sc.nextInt();
        int[] arr1 = new int[n];
        System.out.println("Nhap cac phan tu:");
        for(int i = 0 ; i < n ; i++){
            arr1[i] = sc.nextInt();
        }

        System.out.println("Nhap so phan tu mang B:");
        int m = sc.nextInt();
        int[] arr2 = new int[m];
        System.out.println("Nhap cac phan tu:");
        for(int i = 0 ; i < m ; i++){
            arr2[i] = sc.nextInt();
        }
        if(isChild(arr1 , arr2)){
            System.out.println("Mang B la mang con cua A");
        }else{
            System.out.println("Mang B khong phai la mang con cua A");
        }
    }
}
