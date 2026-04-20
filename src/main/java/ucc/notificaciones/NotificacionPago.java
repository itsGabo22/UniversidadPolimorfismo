package ucc.notificaciones;

import java.util.Date;

import ucc.canales.CanalEnvio;
import ucc.enums.EstadoNotificacion;
import ucc.usuarios.Usuario;

public class NotificacionPago extends Notificacion {
    private double monto;
    private Date fechaVencimiento;

    public NotificacionPago(Long codigo, Usuario destinatario, String mensaje, Date fechaEnvio,
                            EstadoNotificacion estado, double monto, Date fechaVencimiento) {
        super(codigo, destinatario, mensaje, fechaEnvio, estado);
        this.monto = monto;
        this.fechaVencimiento = fechaVencimiento;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    @Override
    public void enviar(CanalEnvio canal) {
        canal.procesarEnvio(this);
    }

    @Override
    public String toString() {
        return "NotificacionPago{" +
                "super=" + super.toString() +
                ", monto=" + monto +
                ", fechaVencimiento=" + fechaVencimiento +
                '}';
    }
}
