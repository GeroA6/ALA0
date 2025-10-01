- Un informe breve que explique:
    - cómo aplicaste el encapsulamiento en tu solución,
    - cómo implementaste las relaciones entre clases,
    - qué validaciones agregaste en los métodos setter.

## Informe
- Use los metodos get() y set() con cada variable, a la vez que .this para no tener erroes de acceso entre los objetos.
- Las relaciones entres las clases estan implementadas con ArrayList para poder almacenar una lista de Materias en cada Estudiante y una lista de Estudiantes en cada Carrera (esta ultima relacion no esta bien aplicada ya que no logre hacer un objeto nuevo de Cerrera y almacenarle Estudiantes) y por ultimo la clase Universidad almacena en un ArrayList las Materias (no lo pude implemetar).
- Las validaciones para los metodos setter las implemete creando una clase ValidadorInput la cual llamo cada vez que voy a usar un .set() en el Main. Ya que por lo que averigue es mala practica agregar validaciones en los .set() porque el metodo no deveria interactuar con el Scanner directamente. La validacion es solamente si se ingresa el campo vacio y en el formato de Int o Double tiene un rango de numeros que acepta, ademas de poder paserle un mensaje por parametros.

## Complicaciones
- Se me dificulto en particular el relacionar las clases, almacenarlas en otras y instanciarlas con datos tomados por teclado en el Main.

