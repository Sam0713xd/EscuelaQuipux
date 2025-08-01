public class Materia {
    private String nombre;
    static int codigo;
    private String profesorEncargado;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public static int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getProfesorEncargado() {
        return profesorEncargado;
    }

    public void setProfesorEncargado(String profesorEncargado) {
        this.profesorEncargado = profesorEncargado;
    }

}