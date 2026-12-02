# Requisitos funcionales - Clínica Veterinaria San Roque

RF01. Registrar pacientes con nombre del animal, especie, edad en años, peso en kilos, nombre del dueño y teléfono.

RF02. Permitir únicamente perros, gatos y conejos como especies registradas.

RF03. Asignar automáticamente un número de ficha único y consecutivo a cada paciente. El primer paciente debe tener la ficha 1.

RF04. No permitir guardar datos inválidos: nombre y datos requeridos no pueden estar vacíos, la edad debe ser mayor o igual a cero y el peso debe ser mayor que cero.

RF05. Cargar al iniciar el programa las siguientes fichas de prueba:

- Ficha 1: Firulais, perro de 12 años, 30 kilos, dueño Andrés Mora, teléfono 0991234567.
- Ficha 2: Misha, gata de 3 años, 4.5 kilos, dueña Carla Vega, teléfono 0987654321.
- Ficha 3: Tambor, conejo de 2 años, 1.8 kilos, dueño Carla Vega, teléfono 0987654321.
- Ficha 4: Rocky, perro de 4 años, 12 kilos, dueño Pedro Ruiz, teléfono 0975551234.

RF06. Buscar pacientes por su número de ficha y mostrar un aviso claro cuando la ficha no exista, sin cerrar el programa.

RF07. Buscar todas las mascotas asociadas al nombre de un dueño.

RF08. Mostrar la lista completa de pacientes registrados.

RF09. Mantener los pacientes sin límite máximo de cantidad durante la ejecución del programa.

RF10. Gestionar una agenda con ocho turnos fijos de una hora: 9:00, 10:00, 11:00, 12:00, 13:00, 14:00, 15:00 y 16:00.

RF11. Permitir asignar como máximo un paciente por turno.

RF12. Mostrar rápidamente los turnos disponibles al solicitar una cita.

RF13. Impedir asignar un turno que ya esté ocupado.

RF14. Unir en una sola operación el asignar turno, atender al paciente y realizar el cobro de la atención.

RF15. Calcular la tarifa base de consulta según la especie: perro 25 dólares, gato 20 dólares y conejo 18 dólares.

RF16. Aplicar un adicional de 5 dólares solo a perros que pesan más de 25 kilos. Esta regla no aplica a gatos ni a conejos.

RF17. Permitir registrar una atención de consulta sin vacunas o con una, dos o tres vacunas.

RF18. Aplicar un costo de 12 dólares por cada vacuna, sin importar la especie o la edad del paciente.

RF19. Aplicar un descuento del 15 % sobre la consulta, pero no sobre las vacunas, a pacientes de 10 años o más.

RF20. Mostrar de forma separada el valor de la consulta, el valor de las vacunas y el total final, usando dólares con centavos.

RF21. Registrar cuántas atenciones se realizaron durante el día y cuánto se recaudó en total.

RF22. Contar al final del día las atenciones realizadas por especie: perros, gatos y conejos.

RF23. Contar al final del día cuántas vacunas se aplicaron para apoyar el pedido de vacunas.

RF24. Mostrar un menú numerado y sencillo para Valeria.

RF25. Repetir el menú después de una opción inválida y continuar funcionando.

RF26. Mantener el programa en ejecución hasta que Valeria elija explícitamente la opción salir.

## Fuera de alcance

- No se solicitarán ni registrarán loros, tortugas ni otras especies exóticas.
- No se implementarán recordatorios por WhatsApp.
- No se implementará el servicio de baño y peluquería.
- No se implementará facturación electrónica.
- No se implementará almacenamiento persistente ni base de datos; los datos estarán disponibles solo durante la ejecución del programa.
- No se implementará una versión con interfaz gráfica.

## Datos constantes definidos por la entrevista

| Concepto | Valor |
|---|---|
Consulta perro | 25.00 dólares |
Consulta gato | 20.00 dólares |
Consulta conejo | 18.00 dólares |
Adicional perro grande | 5.00 dólares si pesa más de 25 kilos |
Costo por vacuna | 12.00 dólares |
Descuento por edad | 15 % sobre consulta si tiene 10 años o más |
Primer turno | 9:00 |
Último turno | 16:00 |
Duración de cada turno | 1 hora |
