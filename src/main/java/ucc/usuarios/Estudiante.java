package ucc.usuarios;

import ucc.enums.Carrera;

public class Estudiante extends Usuario {
    private Carrera carrera;
    private float promedio;

    public Estudiante(Long id, String nombre, String correo, String telefono, String tokenApp,
                      Carrera carrera, float promedio) {
        super(id, nombre, correo, telefono, tokenApp);
        this.carrera = carrera;
        this.promedio = promedio;
    }

    public Carrera getCarrera() {
        return carrera;
    }

    public void setCarrera(Carrera carrera) {
        this.carrera = carrera;
    }

    public float getPromedio() {
        return promedio;
    }

    public void setPromedio(float promedio) {
        this.promedio = promedio;
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "super=" + super.toString() +
                ", carrera=" + carrera +
                ", promedio=" + promedio +
                '}';
    }
}
