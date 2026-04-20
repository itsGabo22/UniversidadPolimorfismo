package ucc.canales;

import java.text.SimpleDateFormat;

import ucc.enums.EstadoNotificacion;
import ucc.notificaciones.Notificacion;
import ucc.usuarios.Usuario;

public class CorreoCanal implements CanalEnvio {
    private String servidorSMTP;
    private int puerto;
    private String correoRemitente;
    private String asunto;

    public CorreoCanal(String servidorSMTP, int puerto, String correoRemitente, String asunto) {
        this.servidorSMTP = servidorSMTP;
        this.puerto = puerto;
        this.correoRemitente = correoRemitente;
        this.asunto = asunto;
    }

    public String getServidorSMTP() {
        return servidorSMTP;
    }

    public void setServidorSMTP(String servidorSMTP) {
        this.servidorSMTP = servidorSMTP;
    }

    public int getPuerto() {
        return puerto;
    }

    public void setPuerto(int puerto) {
        this.puerto = puerto;
    }

    public String getCorreoRemitente() {
        return correoRemitente;
    }

    public void setCorreoRemitente(String correoRemitente) {
        this.correoRemitente = correoRemitente;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    @Override
    public void procesarEnvio(Notificacion notificacion) {
        Usuario destinatario = notificacion.getDestinatario();
        notificacion.setEstado(EstadoNotificacion.PROCESANDO);

        if (destinatario.getCorreo() == null || destinatario.getCorreo().isBlank()) {
            notificacion.setEstado(EstadoNotificacion.FALLIDO);
            System.out.println("[CORREO] Fallo al enviar la notificacion " + notificacion.getCodigo() +
                    ": el usuario " + destinatario.getNombre() + " no tiene correo registrado.");
            return;
        }

        String fechaFormateada = new SimpleDateFormat("dd/MM/yyyy HH:mm").format(notificacion.getFechaEnvio());
        System.out.println("[CORREO] Envio exitoso");
        System.out.println("SMTP: " + servidorSMTP + ":" + puerto);
        System.out.println("Remitente: " + correoRemitente);
        System.out.println("Destinatario: " + destinatario.getCorreo());
        System.out.println("Asunto: " + asunto);
        System.out.println("Fecha: " + fechaFormateada);
        System.out.println("Contenido: " + notificacion.getMensaje());
        System.out.println("Detalle: " + notificacion);
        System.out.println();

        notificacion.setEstado(EstadoNotificacion.ENVIADO);
    }

    @Override
    public String toString() {
        return "CorreoCanal{" +
                "servidorSMTP='" + servidorSMTP + '\'' +
                ", puerto=" + puerto +
                ", correoRemitente='" + correoRemitente + '\'' +
                ", asunto='" + asunto + '\'' +
                '}';
    }
}
