import java.util.Scanner;

void main(){
    IO.println("Ola mundo");
    Scanner sc = new Scanner(System.in);
    String x;
    x = sc.next();
    System.out.println("voce digitou:" + x);

    int y;
    y = sc.nextInt();
    System.out.println("voce digitou:" + y);

    sc.close();
}