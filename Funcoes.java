//Funções
//representam um processamento que possui um significado
//prinicipais vantagens: modularização, delegação e reaproveitamento

//dados de entrada e saída
//funções podem receber dados de entrada(parametros ou argumentos)
//funções podem ou não retornar uma saída
//em orientação a objetos, funções em classes recebem o nome de métodos

import java.util.Scanner;

public class Funcoes {

    public static void main(String[] args){

        //raiz quadrada Math.sqrt()
        // double x = Math.sqrt(25.0);

        // System.out.println(x);

        Scanner sc = new Scanner (System.in);
        System.out.println("Enter three numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int higher = max(a, b, c);

        showResult(higher);

        sc.close();

    }

    public static int max(int x, int y, int z){
        int aux;

        if (x > y && x > z){
            aux = x;
        } else if(y > x && y > z){
            aux = y;
        } else {
            aux = z;
        }
        return aux;

    }

    public static void showResult(int value){
        System.out.println("Higher = " + value);
    }
    
}
