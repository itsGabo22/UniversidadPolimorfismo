package ucc.notificaciones;

import java.util.Date;

import ucc.canales.CanalEnvio;
import ucc.enums.EstadoNotificacion;
import ucc.usuarios.Usuario;

public class NotificacionCalificacion extends Notificacion {
    private String materia;
    private float nota;

    public NotificacionCalificacion(Long codigo, Usuario destinatario, String mensaje, Date fechaEnvio,
                                    EstadoNotificacion estado, String materia, float nota) {
        super(codigo, destinatario, mensaje, fechaEnvio, estado);
        this.materia = materia;
        this.nota = nota;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public float getNota() {
        return nota;
    }

    public void setNota(float nota) {
        this.nota = nota;
    }

    @Override
    public void enviar(CanalEnvio canal) {
        canal.procesarEnvio(this);
    }

    @Override
    public String toString() {
        return "NotificacionCalificacion{" +
                "super=" + super.toString() +
                ", materia='" + materia + '\'' +
                ", nota=" + nota +
                '}';
    }
}
