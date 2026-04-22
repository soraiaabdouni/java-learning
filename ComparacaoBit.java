// &: operação E bit a bit
// | : operação OU bit a bit
// ^ : operação OU-exclusivo bit a bit (XOR - verdadeira apenas quando uma das condições é verdadeira)

// faz a comparação entre pares de cada bit de números bináros
// ex:
// 89: 0101 1001
// 60: 0011 1100

// &: 0001 1000 (24)
// |: 0111 1101 (125)
// ^: 0110 0101 (101)
import java.util.Scanner;

public class ComparacaoBit {

    public static void main(String[] args){
        int n1 = 89;
        int n2 = 60;
        System.out.println(n1 & n2);
        System.out.println(n1 | n2);
        System.out.println(n1 ^ n2);

        Scanner sc = new Scanner(System.in);

        int mask = 0b100000;
        int n = sc.nextInt();
        
        if((n & mask) != 0){
            System.out.println("6th bit is true.");
        }else{
            System.out.println("6th bit is false");
        }

        sc.close();

    }
}

