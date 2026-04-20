package ucc;

import java.util.Calendar;
import java.util.Date;

import ucc.canales.AppCanal;
import ucc.canales.CorreoCanal;
import ucc.canales.SMSCanal;
import ucc.enums.Carrera;
import ucc.enums.EstadoNotificacion;
import ucc.gestion.GestorNotificaciones;
import ucc.notificaciones.NotificacionCalificacion;
import ucc.notificaciones.NotificacionCancelacionClase;
import ucc.notificaciones.NotificacionInscripcionEvento;
import ucc.notificaciones.NotificacionPago;
import ucc.usuarios.Estudiante;

public class Main {
    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante(
                1L,
                "Gabriel Paz",
                "gabriel.pazg@universidaducc.edu",
                "+573164172094",
                "token-app-est-001",
                Carrera.INGENIERIA,
                4.6f
        );

        CorreoCanal correoCanal = new CorreoCanal(
                "smtp.universidaducc.edu",
                587,
                "notificaciones@universidaducc.edu",
                "Actualizacion academica"
        );
        SMSCanal smsCanal = new SMSCanal("TwilioCampus", 120);
        AppCanal appCanal = new AppCanal("https://push.universidaducc.edu/api", "ALTA");

        Date ahora = new Date();

        NotificacionCalificacion notificacionCalificacion = new NotificacionCalificacion(
                1001L,
                estudiante,
                "Tu nota final de Diseño de Software fue publicada.",
                ahora,
                EstadoNotificacion.PENDIENTE,
                "Diseño de Software",
                4.8f
        );

        NotificacionPago notificacionPago = new NotificacionPago(
                1002L,
                estudiante,
                "Tienes un pago pendiente de matricula del periodo 2026-1.",
                ahora,
                EstadoNotificacion.PENDIENTE,
                1850000.0,
                sumarDias(ahora, 7)
        );

        NotificacionCancelacionClase notificacionCancelacionClase = new NotificacionCancelacionClase(
                1003L,
                estudiante,
                "La clase de Calculo Vectorial fue cancelada por mantenimiento del bloque B.",
                ahora,
                EstadoNotificacion.PENDIENTE,
                "Calculo Vectorial",
                "Mantenimiento del bloque B"
        );

        NotificacionInscripcionEvento notificacionInscripcionEvento = new NotificacionInscripcionEvento(
                1004L,
                estudiante,
                "Tu inscripcion al evento Feria de Innovacion fue confirmada.",
                ahora,
                EstadoNotificacion.PENDIENTE,
                "Feria de Innovacion",
                "Auditorio Central",
                sumarDias(ahora, 14)
        );

        GestorNotificaciones gestor = new GestorNotificaciones();
        gestor.agregarNotificacion(notificacionCalificacion);
        gestor.agregarNotificacion(notificacionPago);
        gestor.agregarNotificacion(notificacionCancelacionClase);
        gestor.agregarNotificacion(notificacionInscripcionEvento);

        System.out.println("=== DATOS DEL ESTUDIANTE ===");
        System.out.println(estudiante);
        System.out.println();

        System.out.println("=== ENVIO POLIMORFICO DE NOTIFICACIONES ===");
        gestor.enviarNotificacion(notificacionCalificacion, correoCanal);
        gestor.enviarNotificacion(notificacionPago, smsCanal);
        gestor.enviarNotificacion(notificacionCancelacionClase, appCanal);
        gestor.enviarNotificacion(notificacionInscripcionEvento, correoCanal);

        System.out.println("=== ESTADO FINAL DEL REGISTRO ===");
        System.out.println(gestor);
    }

    private static Date sumarDias(Date fechaBase, int dias) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fechaBase);
        calendar.add(Calendar.DAY_OF_MONTH, dias);
        return calendar.getTime();
    }
}
