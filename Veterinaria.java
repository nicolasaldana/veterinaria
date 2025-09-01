import java.util.ArrayList;
 import java.util.Scanner;
public class Veterinaria {
    public ArrayList<Mascota> mascotas;
    public ArrayList<Cita> citas;
    Scanner sc=new Scanner(System.in);

    public Veterinaria() {
        mascotas = new ArrayList<>();
        citas = new ArrayList<>();
    }

    public void agregarMascota(Mascota mascota) {
        System.out.println("Ingrese el nombre de la mascota:");
        String nombre = sc.next();
        System.out.println("Ingrese el tipo de animal de la mascota como(perro,gato,etc):");
        String tipoanimal = sc.next();
        System.out.println("Ingrese la edad de la mascota:");
        int edad = sc.nextInt();

        mascotas.add(new Mascota(nombre,tipoanimal, edad));
        System.out.println("Mascota registrada exitosamente.");
    }

 public void agendarCita() {
    System.out.println("Ingrese la fecha de la cita (dd/mm/yyyy):");
    String fecha = sc.next();
    System.out.println("Ingrese la hora de la cita (hh:mm):");
    String hora = sc.next();
    System.out.println("Ingrese el motivo de la cita:");
    String motivo = sc.next();
    System.out.println("Ingrese el nombre de la mascota para la cita:");
    String nombreMascota = sc.next();

    Mascota mascota = buscarMascota(nombreMascota);

    if (mascota != null) {
        Cita nuevaCita = new Cita(fecha, hora, motivo, mascota);
        citas.add(nuevaCita);
        System.out.println("Cita agendada exitosamente para la mascota " + mascota.nombre);
    } else {
        System.out.println("Mascota no encontrada.");
    }
}

public Mascota buscarMascota(String nombre) {
    for (Mascota mascota : mascotas) {
        if (mascota.nombre.equalsIgnoreCase(nombre)) {
            return mascota;
        }
    }
    return null;
}

}




