# DriveFX · Conducción cenital

## Enunciado
Crear una conducción arcade en una pista fija, con física simplificada y tres puntos de control. El modelo inicial contiene la física básica; el reto es conectar eventos, tiempo, colisiones y estado.

## Requisitos obligatorios
1. W/S o flechas: acelerar y frenar; A/D o flechas: girar; admitir teclas simultáneas.
2. Implementar movimiento con delta time e inercia; limpiar teclas al perder foco.
3. Impedir salir de pista y atravesar obstáculos rectangulares; detener o rebotar al colisionar.
4. Contar vueltas pasando tres controles en orden; no contar pasos repetidos.
5. Mostrar velocidad, vueltas y cronómetro con propiedades y binding.
6. Escape pausa/reanuda; R reinicia; seleccionar tipo de vehículo con el ratón.

## Pruebas de aceptación
- [ ] W+D mueve y gira simultáneamente.
- [ ] Al soltar el acelerador el coche pierde velocidad gradualmente.
- [ ] Cambiar de ventana mientras se pulsa W no deja el acelerador activado.
- [ ] Cruzar únicamente la meta no incrementa vueltas.
- [ ] Pausar congela tiempo y posición.

## Ampliaciones voluntarias
- Marcha atrás, fantasma de vuelta rápida, efectos de partículas.

## Rúbrica (10 puntos)
- Entrada de teclado 2
- Física y colisiones 3
- Controles y vueltas 2
- Binding y estados 2
- Pruebas/documentación 1

## Entrega
Código Maven, README con controles y decisiones, capturas y pruebas. No se evalúa el aspecto visual por encima del funcionamiento.

## Ejecución
JDK 21 y Maven. Abrir la carpeta en NetBeans. `mvn clean javafx:run` y `mvn clean test`. Los TODO del punto de partida están sin implementar deliberadamente.

Para evitar confundir un archivo JAR con una aplicación autónoma, consulta DISTRIBUCION.md del repositorio de ejemplos. La CI verifica compilación y tests de modelo, no interacción gráfica.
