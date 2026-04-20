package ucc.notificaciones;

import java.util.Date;

import ucc.canales.CanalEnvio;
import ucc.enums.EstadoNotificacion;
import ucc.usuarios.Usuario;

public class NotificacionInscripcionEvento extends Notificacion {
    private String nombreEvento;
    private String lugar;
    private Date fechaEvento;

    public NotificacionInscripcionEvento(Long codigo, Usuario destinatario, String mensaje, Date fechaEnvio,
                                         EstadoNotificacion estado, String nombreEvento, String lugar,
                                         Date fechaEvento) {
        super(codigo, destinatario, mensaje, fechaEnvio, estado);
        this.nombreEvento = nombreEvento;
        this.lugar = lugar;
        this.fechaEvento = fechaEvento;
    }

    public String getNombreEvento() {
        return nombreEvento;
    }

    public void setNombreEvento(String nombreEvento) {
        this.nombreEvento = nombreEvento;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public Date getFechaEvento() {
        return fechaEvento;
    }

    public void setFechaEvento(Date fechaEvento) {
        this.fechaEvento = fechaEvento;
    }

    @Override
    public void enviar(CanalEnvio canal) {
        canal.procesarEnvio(this);
    }

    @Override
    public String toString() {
        return "NotificacionInscripcionEvento{" +
                "super=" + super.toString() +
                ", nombreEvento='" + nombreEvento + '\'' +
                ", lugar='" + lugar + '\'' +
                ", fechaEvento=" + fechaEvento +
                '}';
    }
}
