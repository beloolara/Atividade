import java.util.Random;
import java.util.Scanner;

public class Atividade1 {
   public  static void main(String[] args) {

    
    Random rand = new Random();
    int n = rand.nextInt(51);
    Scanner scan;
    scan = new Scanner(System.in);
    int palp, tentativas = 0;

     
    do{
    System.out.printf("Digite um número entre 0 e 50: ");
    palp = scan.nextInt();

    if(palp == n){
        System.out.println("\nAcertou!");
        tentativas++;
        System.out.printf("\nQuantidade de tentativas: %d\n", tentativas);
        break;
    }
    else if (palp < n){
        System.out.println("\nPalpite menor!");
        tentativas++;
        System.out.printf("\nQuantidade de tentativas: %d", tentativas);
    }
    else {
        System.out.println("\nPalpite maior!");
        tentativas++;
        System.out.printf("\nQuantidade de tentativas: %d", tentativas);
    }

    }while(n != palp);
      

   }
}