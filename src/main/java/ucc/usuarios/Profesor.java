package ucc.usuarios;

public class Profesor extends Usuario {
    private String especialidad;

    public Profesor(Long id, String nombre, String correo, String telefono, String tokenApp, String especialidad) {
        super(id, nombre, correo, telefono, tokenApp);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return "Profesor{" +
                "super=" + super.toString() +
                ", especialidad='" + especialidad + '\'' +
                '}';
    }
}
