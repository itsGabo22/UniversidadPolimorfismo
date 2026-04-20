package ucc.canales;

import ucc.notificaciones.Notificacion;

public interface CanalEnvio {
    void procesarEnvio(Notificacion notificacion);
}
