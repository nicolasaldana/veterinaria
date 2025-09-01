public class Cita {
    public String fecha;
    public String hora;
    public String motivo;
    public Mascota mascota;

    public Cita(String fecha, String hora, String motivo, Mascota mascota) {
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.mascota = mascota;

    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public void mostrarCitas() {
        System.out.println("Fecha: " + fecha);
        System.out.println("Hora: " + hora);
        System.out.println("Motivo: " + motivo);
        if (mascota != null) {
            System.out.println("Mascota: " + mascota.nombre + ", Tipo: " + mascota.tipoanimal + ", Edad: " + mascota.edad);
        } else {
            System.out.println("Mascota: No asignada");
        }
    }


}
