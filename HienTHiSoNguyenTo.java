import java.util.Scanner;
public class HienTHiSoNguyenTo {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println(" số nguyên tố nhỏ hơn 100 là :");
        int dem = 0;
        int soNguyenTo = 2;

        while (soNguyenTo < 100){
            boolean laSoNguyenTo = true;
            for (int i = 2; i < soNguyenTo;i++){
                if(soNguyenTo % i == 0){
                    laSoNguyenTo = false;
                    break;
                }
            }
            if(laSoNguyenTo){
                System.out.print(soNguyenTo+" ");
                dem++;
            }
            soNguyenTo++;
        }
        System.out.println();
        System.out.println("Có tổng cộng là : "+dem+" số nguyên tố nhỏ hơn 100");
    }
}
