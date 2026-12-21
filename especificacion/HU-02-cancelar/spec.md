# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva de laboratorio **para** liberar el horario cuando ya no necesite utilizarlo.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado que un estudiante tiene una reserva propia existente, cuando solicita cancelarla con al menos 1 hora de anticipación respecto a su inicio, entonces el sistema cancela la reserva, el laboratorio queda libre en ese horario y la reserva deja de contar para el límite del estudiante.

- **CA-07 · Cancelación tardía.** Dado que un estudiante tiene una reserva propia existente, cuando solicita cancelarla con menos de 1 hora de anticipación respecto a su inicio, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».

- **CA-08 · Reserva de otra persona.** Dado que existe una reserva realizada por otro estudiante, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «Solo quien hizo la reserva puede cancelarla».

- **CA-09 · Reserva inexistente.** Dado que no existe una reserva con el identificador proporcionado, cuando un estudiante solicita cancelarla, entonces el sistema rechaza la cancelación con el mensaje «La reserva no existe».

## Fuera de alcance

- Modificación de la fecha, hora o duración de una reserva existente.
