# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva de laboratorio **para** liberar el horario cuando ya no necesite utilizarlo.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado un estudiante con una reserva registrada a su nombre, cuando solicita cancelarla dentro del tiempo permitido, entonces el sistema cancela la reserva.
  [NECESITA ACLARACIÓN: ¿con cuánta anticipación mínima se puede cancelar una reserva?]
  [NECESITA ACLARACIÓN: después de cancelar, ¿qué pasa con el laboratorio y con el límite de reservas del estudiante?]

- **CA-07 · Cancelación tardía.** Dado un estudiante con una reserva registrada, cuando solicita cancelarla fuera del tiempo permitido, entonces el sistema rechaza la cancelación con el mensaje «[COMPLETAR]».

- **CA-08 · Reserva de otra persona.** Dado un estudiante y una reserva registrada a nombre de otro estudiante, cuando intenta cancelar dicha reserva, entonces [COMPLETAR].
  [NECESITA ACLARACIÓN: ¿puede un estudiante cancelar la reserva de otro? ¿Qué mensaje se muestra?]

- **CA-09 · Reserva inexistente.** Dado un número de reserva que no existe, cuando un estudiante solicita cancelarla, entonces el sistema rechaza la cancelación con el mensaje «[COMPLETAR]».

## Fuera de alcance

- Modificación de la fecha, hora o duración de una reserva existente.
