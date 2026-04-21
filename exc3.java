package exmaple;

import java.util.Scanner;

public class exc3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chiều rộng  ");
        float  width = sc.nextFloat();
        System.out.print("nhập chiều cao   ");
        float height = sc.nextFloat();
        float dientich = width * height  ;
        float chuvi = 2*(width * height) ;
        System.out.println("điện tích hình chữ nhật   =" + dientich);
        System.out.println("chu vi hình chữ nhật    =" + chuvi);
        sc.close();
    }
}
