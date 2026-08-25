public class StudentReport {

    public void generarReporte(StudentModel estudiante) {
    System.out.println("===== REPORTE DEL ESTUDIANTE =====");
    System.out.println("Nombre: " + estudiante.getNombre());
    System.out.println("Edad: " + estudiante.getEdad());
}
}