package ucc.canales;

import ucc.enums.EstadoNotificacion;
import ucc.notificaciones.Notificacion;
import ucc.usuarios.Usuario;

public class SMSCanal implements CanalEnvio {
    private String proveedorSMS;
    private int limiteCaracteres;

    public SMSCanal(String proveedorSMS, int limiteCaracteres) {
        this.proveedorSMS = proveedorSMS;
        this.limiteCaracteres = limiteCaracteres;
    }

    public String getProveedorSMS() {
        return proveedorSMS;
    }

    public void setProveedorSMS(String proveedorSMS) {
        this.proveedorSMS = proveedorSMS;
    }

    public int getLimiteCaracteres() {
        return limiteCaracteres;
    }

    public void setLimiteCaracteres(int limiteCaracteres) {
        this.limiteCaracteres = limiteCaracteres;
    }

    @Override
    public void procesarEnvio(Notificacion notificacion) {
        Usuario destinatario = notificacion.getDestinatario();
        notificacion.setEstado(EstadoNotificacion.PROCESANDO);

        if (destinatario.getTelefono() == null || destinatario.getTelefono().isBlank()) {
            notificacion.setEstado(EstadoNotificacion.FALLIDO);
            System.out.println("[SMS] Fallo al enviar la notificacion " + notificacion.getCodigo() +
                    ": el usuario " + destinatario.getNombre() + " no tiene telefono registrado.");
            return;
        }

        String contenido = notificacion.getMensaje();
        if (contenido.length() > limiteCaracteres) {
            contenido = contenido.substring(0, Math.max(0, limiteCaracteres - 3)) + "...";
        }

        System.out.println("[SMS] Envio exitoso");
        System.out.println("Proveedor: " + proveedorSMS);
        System.out.println("Destino: " + destinatario.getTelefono());
        System.out.println("Codigo notificacion: " + notificacion.getCodigo());
        System.out.println("Contenido: " + contenido);
        System.out.println();

        notificacion.setEstado(EstadoNotificacion.ENVIADO);
    }

    @Override
    public String toString() {
        return "SMSCanal{" +
                "proveedorSMS='" + proveedorSMS + '\'' +
                ", limiteCaracteres=" + limiteCaracteres +
                '}';
    }
}
