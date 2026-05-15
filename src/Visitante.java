import java.util.Scanner;

public class Visitante{

    private String nombre;
    private int edad;
    private String cedula;

    public Visitante(){

       setNombre("");
       setEdad( 0);
       setCedula( "");
    }

    public Visitante(String nombre, int edad, String cedula){
        
       setNombre(nombre);
       setEdad(edad);
       setCedula(cedula);
    }

    public String getNombre(){
        return nombre;
    }
    public int getEdad(){
        return edad;
    }
    public String getCedula(){
        return cedula;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setEdad(int edad){
        this.edad = edad;
    }
    public void setCedula(String cedula){
        this.cedula = cedula;
    }

    public void leer(){
    
        Scanner sc = new Scanner(System.in);
        System.out.printf("Escriba el nombre: ");
        String nombre = sc.nextLine();
        System.out.printf("Escriba la edad: ");
        int edad = sc.nextInt();
        System.out.printf("Digite la cedula: ");
        sc.nextLine();
        String cedula = sc.nextLine();
        setNombre(nombre);
        setEdad(edad);
        setCedula(cedula);

    }

    public void imprimir(){
        System.out.println("Nombre: " + getNombre());
        System.out.println("Edad: " + getEdad());
        System.out.println("Cedula:" + getCedula());
    }
}