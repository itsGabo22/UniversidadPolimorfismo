package ucc.canales;

import ucc.enums.EstadoNotificacion;
import ucc.notificaciones.Notificacion;
import ucc.usuarios.Usuario;

public class AppCanal implements CanalEnvio {
    private String apiGatewayPush;
    private String prioridad;

    public AppCanal(String apiGatewayPush, String prioridad) {
        this.apiGatewayPush = apiGatewayPush;
        this.prioridad = prioridad;
    }

    public String getApiGatewayPush() {
        return apiGatewayPush;
    }

    public void setApiGatewayPush(String apiGatewayPush) {
        this.apiGatewayPush = apiGatewayPush;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    @Override
    public void procesarEnvio(Notificacion notificacion) {
        Usuario destinatario = notificacion.getDestinatario();
        notificacion.setEstado(EstadoNotificacion.PROCESANDO);

        if (destinatario.getTokenApp() == null || destinatario.getTokenApp().isBlank()) {
            notificacion.setEstado(EstadoNotificacion.FALLIDO);
            System.out.println("[APP] Fallo al enviar la notificacion " + notificacion.getCodigo() +
                    ": el usuario " + destinatario.getNombre() + " no tiene token de app registrado.");
            return;
        }

        System.out.println("[APP] Envio exitoso");
        System.out.println("Gateway: " + apiGatewayPush);
        System.out.println("Prioridad: " + prioridad);
        System.out.println("Token destino: " + destinatario.getTokenApp());
        System.out.println("Titulo: Notificacion universitaria #" + notificacion.getCodigo());
        System.out.println("Contenido: " + notificacion.getMensaje());
        System.out.println();

        notificacion.setEstado(EstadoNotificacion.ENVIADO);
    }

    @Override
    public String toString() {
        return "AppCanal{" +
                "apiGatewayPush='" + apiGatewayPush + '\'' +
                ", prioridad='" + prioridad + '\'' +
                '}';
    }
}
