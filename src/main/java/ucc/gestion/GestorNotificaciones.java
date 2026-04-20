package ucc.gestion;

import java.util.ArrayList;
import java.util.List;

import ucc.canales.CanalEnvio;
import ucc.notificaciones.Notificacion;

public class GestorNotificaciones {
    private List<Notificacion> registroNotificaciones;

    public GestorNotificaciones() {
        this.registroNotificaciones = new ArrayList<>();
    }

    public List<Notificacion> getRegistroNotificaciones() {
        return registroNotificaciones;
    }

    public void setRegistroNotificaciones(List<Notificacion> registroNotificaciones) {
        this.registroNotificaciones = registroNotificaciones;
    }

    public void agregarNotificacion(Notificacion notificacion) {
        registroNotificaciones.add(notificacion);
    }

    public void enviarNotificacion(Notificacion notificacion, CanalEnvio canal) {
        if (!registroNotificaciones.contains(notificacion)) {
            agregarNotificacion(notificacion);
        }
        notificacion.enviar(canal);
    }

    public void enviarTodas(CanalEnvio canalPorDefecto) {
        for (Notificacion notificacion : registroNotificaciones) {
            if (notificacion != null) {
                notificacion.enviar(canalPorDefecto);
            }
        }
    }

    @Override
    public String toString() {
        return "GestorNotificaciones{" +
                "registroNotificaciones=" + registroNotificaciones +
                '}';
    }
}
