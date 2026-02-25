
package Ex1;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // Phần 1:
    public static void sumNumbers(){
        System.out.println("Phần 1:");
        System.out.println("Nhập chuỗi:");
        String input = sc.nextLine();
        if(input.trim().isEmpty()){
            System.out.println("Loi: Không nhập nội dung");
            return;
        }
        int sum = 0;
        String number = "";
        for(int i = 0 ; i < input.length() ; i++){
            char ch = input.charAt(i);
            if(Character.isDigit(ch)){
                number += ch;
            }
            else{
                if(!number.isEmpty()){
                    sum += Integer.parseInt(number);
                    number = "";
                }
            }
        }

        if(!number.isEmpty()){
            sum += Integer.parseInt(number);
        }
        System.out.println(sum);
    }



    // Phần 2:

    public static void countCharacter(){
        System.out.println("Phần 2");
        System.out.println("Nhập chuỗi:");
        String input = sc.nextLine();
        if(input.trim().isEmpty()){
            System.out.println("LỖi: không nhập nội dung");
            return;
        }
        int length = input.length();
        char[] counted = new char[length];
        int size = 0;
        for(int i = 0 ; i < length ; i++){
            char ch = input.charAt(i);
            boolean existed = false;
            for(int j = 0 ; j < size ; j++){
                if(counted[j] == ch){
                    existed = true;
                    break;
                }
            }

            if(!existed){
                counted[size++] = ch;
                int count = 0;
                for(int k = 0 ; k < length ; k++){
                    if(input.charAt(k) == ch){
                        count++;
                    }
                }
                if(ch == ' '){
                    System.out.println(" : " + count);
                }
                else{
                    System.out.println(ch + " : " + count);
                }
            }
        }
    }


    public static void main(String[] args){
        sumNumbers();
        countCharacter();
    }
}

