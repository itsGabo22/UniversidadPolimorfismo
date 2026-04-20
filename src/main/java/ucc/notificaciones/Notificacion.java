package ucc.notificaciones;

import java.util.Date;

import ucc.canales.CanalEnvio;
import ucc.enums.EstadoNotificacion;
import ucc.usuarios.Usuario;

public abstract class Notificacion {
    private Long codigo;
    private Usuario destinatario;
    private String mensaje;
    private Date fechaEnvio;
    private EstadoNotificacion estado;

    protected Notificacion(Long codigo, Usuario destinatario, String mensaje, Date fechaEnvio,
                           EstadoNotificacion estado) {
        this.codigo = codigo;
        this.destinatario = destinatario;
        this.mensaje = mensaje;
        this.fechaEnvio = fechaEnvio;
        this.estado = estado;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public Usuario getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(Usuario destinatario) {
        this.destinatario = destinatario;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Date getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(Date fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public EstadoNotificacion getEstado() {
        return estado;
    }

    public void setEstado(EstadoNotificacion estado) {
        this.estado = estado;
    }

    public abstract void enviar(CanalEnvio canal);

    @Override
    public String toString() {
        return "Notificacion{" +
                "codigo=" + codigo +
                ", destinatario=" + destinatario +
                ", mensaje='" + mensaje + '\'' +
                ", fechaEnvio=" + fechaEnvio +
                ", estado=" + estado +
                '}';
    }
}
