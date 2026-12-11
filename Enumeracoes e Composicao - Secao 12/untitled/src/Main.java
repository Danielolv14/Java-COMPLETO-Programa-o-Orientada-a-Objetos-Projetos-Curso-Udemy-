import java.util.Date;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int c1 = sc.nextInt();
        int c2 = sc.nextInt();
        int c3 = sc.nextInt();

        int maior = c1;

            if(maior < c2){
                maior = c2;
                    if(maior < c3){
                        maior =c3;
                        System.out.println(maior);
                    } else{
                        System.out.println(maior);
                    }
            } else {
                if(maior < c3){
                    System.out.println(c3);
                }else System.out.println(maior);
            }
    }
}