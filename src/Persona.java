import java.util.Scanner;

class Persona {
    private String nombre;
    private String profesion;
    private int edad;

    public void setNombre(String nombre) {
        if(nombre != null && !nombre.isEmpty()) this.nombre = nombre;
    }
    public String getNombre() { return nombre; }

    public void setProfesion(String profesion) {
        if(profesion != null && !profesion.isEmpty()) this.profesion = profesion;
    }
    public String getProfesion() { return profesion; }

    public void setEdad(int edad) {
        if(edad > 0) this.edad = edad;
    }
    public int getEdad() { return edad; }
}
