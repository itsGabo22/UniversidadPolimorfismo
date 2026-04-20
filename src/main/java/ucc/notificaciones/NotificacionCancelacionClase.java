package ucc.notificaciones;

import java.util.Date;

import ucc.canales.CanalEnvio;
import ucc.enums.EstadoNotificacion;
import ucc.usuarios.Usuario;

public class NotificacionCancelacionClase extends Notificacion {
    private String nombreClase;
    private String motivo;

    public NotificacionCancelacionClase(Long codigo, Usuario destinatario, String mensaje, Date fechaEnvio,
                                        EstadoNotificacion estado, String nombreClase, String motivo) {
        super(codigo, destinatario, mensaje, fechaEnvio, estado);
        this.nombreClase = nombreClase;
        this.motivo = motivo;
    }

    public String getNombreClase() {
        return nombreClase;
    }

    public void setNombreClase(String nombreClase) {
        this.nombreClase = nombreClase;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    @Override
    public void enviar(CanalEnvio canal) {
        canal.procesarEnvio(this);
    }

    @Override
    public String toString() {
        return "NotificacionCancelacionClase{" +
                "super=" + super.toString() +
                ", nombreClase='" + nombreClase + '\'' +
                ", motivo='" + motivo + '\'' +
                '}';
    }
}
