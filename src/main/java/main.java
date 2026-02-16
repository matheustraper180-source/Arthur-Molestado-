import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
       String nome;
        System.out.print("Digite seu Nome: ");
       nome = sc.nextLine();
       System.out.print("Digite o valor da Justiça 1: ");
       double J1 = sc.nextDouble();

        System.out.print("Digite o valor da Justiça 2: ");
        double J2 = sc.nextDouble();

        System.out.print("Digite o valor da Justiça 3: ");
        double J3 = sc.nextDouble();

        System.out.print("Digite o valor da Justiça 4: ");
        double J4 = sc.nextDouble();

        double Justiça = (J1 + J2 + J3 + J4) / 4.0;
        System.out.println("Justiça Feita Com:  " + Justiça);

       //if  -> se, elf -> se não

         if (J1 >= 6.5 ) {
             System.out.println("Justiça Feita");
         } else if (J1 >= 5.0) {

             System.out.println("Melhore sua Justiça");

         } else {
             System.out.println("Justiça Falha");

         }



    }







}
