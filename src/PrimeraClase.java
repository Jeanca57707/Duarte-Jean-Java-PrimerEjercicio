import java.util.ArrayList;

public class PrimeraClase{

    public static void main(String[] args){

       ArrayList<Visitante> lista = new ArrayList<>();

       System.out.println("\n------------INGRESION DE VISITANTES----------\n");

       for(int i = 0; i < 5; i ++){

        System.out.println("Visitante " + (i + 1) +":\n" );
        Visitante nuevo = new Visitante();
        nuevo.leer();
        lista.add(nuevo);
        System.out.println();
       }

       System.out.println("\n----------------VISITANTES-----------------\n");

       for (int i = 0; i < 5; i ++){
        System.out.println("Visitante " + (i + 1) + "\n");
        lista.get(i).imprimir();
        System.out.println();
       }
    }
}