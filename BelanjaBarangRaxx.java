import java.util.Scanner;

public class BelanjaBarangRaxx {
     public static void main(String[] args) {
        Scanner input = new  Scanner (System.in);
        

        System.out.print("Nama Barang 1: ");
        String sayur1 = input.nextLine();
        System.out.print("Harga " + sayur1 + ": ");
        double h1 = input.nextDouble();
        input.nextLine();
        
        System.out.print("Nama Barang 2: ");
        String apel1 = input.nextLine();
        System.out.print("Harga " + apel1 + ": ");
        double h2 = input.nextDouble();

        double total = h1 + h2;

        System.out.println("_");
        System.out.println("");
        System.out.println("Total harga " + sayur1 +" Dan " + apel1 + " adalah");
        System.out.println(total);
     } 
}
