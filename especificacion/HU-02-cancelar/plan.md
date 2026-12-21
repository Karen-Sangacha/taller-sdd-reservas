# Plan técnico · HU-02

## Decisiones

- Método nuevo en `ServicioReservas`: `public void cancelar(int id, String estudiante, LocalDateTime ahora)`.
- La hora actual se recibe mediante el parámetro `ahora` de tipo `LocalDateTime`, respetando el principio 6 de la constitución. No se utiliza `LocalDateTime.now()`.
- CA-07: lanzar `IllegalStateException` cuando la cancelación se realiza con menos de 1 hora de anticipación.
- CA-08: lanzar `IllegalArgumentException` cuando la reserva pertenece a otro estudiante.
- CA-09: lanzar `IllegalArgumentException` cuando la reserva no existe.
- CA-06: eliminar la reserva de la lista en memoria para liberar el laboratorio y recuperar el cupo del estudiante.
- Los mensajes de error serán exactamente los definidos en `spec.md`.

## Pruebas

- Archivo de pruebas: `src/test/java/reservas/CancelarTest.java`.
- Utilizar JUnit y relacionar cada prueba con su criterio de aceptación mediante el comentario `// Verifica: CA-xx`.
- Verificar también que se permita cancelar exactamente 1 hora antes del inicio.
