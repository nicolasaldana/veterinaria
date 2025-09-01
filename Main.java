 import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Veterinaria veterinaria = new Veterinaria();
        int opcion;

        do{
            System.out.println(" MENÚ VETERINARIA ");
            System.out.println("1. Registrar mascota");
            System.out.println("2. agendar cita");
            System.out.println("3. mostrar citas ");
            System.out.println("4. salir");
            System.out.print("Seleccione una opción:");
            opcion = sc.nextInt();
            sc.nextLine();
            switch(opcion) {
                case 1:
                    veterinaria.agregarMascota(null);
                break;
                case 2:
                    veterinaria.agendarCita();
                    break;
                case 3:
                    for (Cita c : veterinaria.citas) {
                        c.mostrarCitas();
                    }
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }while(opcion != 4);
    }
}
