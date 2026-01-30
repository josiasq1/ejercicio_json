public class Main {
    static void main() {
        try {
            ConnectionBBDD.getConnectionMongo();
            System.out.println("Conexión correcta a PostgreSQL.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        Alumno alumno = new Alumno();

        // Llama al metodo para ver los alumnos
            //  alumno.listarAlumnos();

        // Insertar Alumno
            //  alumno.insertAlumno("ana", "Vázqyuiuyiuez", "Guerreyiuuro", 55);

        // Actualizar Alumno
            //  alumno.actualizarAlumno("rere", "reewrwere", "Bláretrterrewrsquez", "Gütretertera", 99);

        // Borrar Alumno
            //  alumno.deleteByName("ana");
    }
}
