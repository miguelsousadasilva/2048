# 2048 en la terminal

Juego del 2048 para la terminal, escrito en Java. Se juega hasta ganar (con opción de seguir) o hasta perder. Está hecho con programación estructurada: métodos, matrices y arrays.

## Dificultad percibida

**12/20  ▰▰▰▰▰▰▰▰▰▰▰▰▱▱▱▱▱▱▱▱  profundidad 3/7 · conceptos 9/13** 

Puntuación autopercibida de 1 a 20. La asigno yo según mi nivel en el momento de hacer el proyecto, así que no es una medida objetiva: el mismo proyecto me puntuaría distinto en otro momento. Se compone de dos partes:

│ **Profundidad (de 1 a 7):** la extensión del trabajo, es decir, cuánto hay que construir. Todo proyecto tiene algo de extensión, por lo que el mínimo es 1. El 7 es la mayor extensión de trabajo que puedo abarcar en el momento en que lo hago.  
│ **Conceptos (de 0 a 13):** la distancia entre lo que sé y lo que necesito para hacer el proyecto. Valoro el conjunto de conceptos necesarios según lo lejos que están de mi nivel actual. Un concepto que ya domino y sé aplicar al instante cuenta 0. Un concepto que no conozco nunca cuenta 0 y suelen partir del 5, aunque sea obvio, tengo que alcanzarlo, y la puntuación sube cuanto más lejos está. El 13 representa conceptos que no puedo alcanzar con mi nivel, algo que impediría terminar el proyecto, así que un proyecto terminado nunca llega a esa puntuación.  
  
## Cómo se juega

│ Mueve las fichas con `w` (arriba), `a` (izquierda), `s` (abajo) y `d` (derecha), y confirma con Enter. Solo se aceptan letras minúsculas; cualquier otra entrada se ignora y el programa sigue esperando.  
│ Al mover, todas las fichas se deslizan hacia ese lado. Si dos fichas iguales chocan, se funden en una de doble valor y ese valor se suma a la puntuación. Una ficha solo se funde una vez por movimiento.  
│ Cada movimiento que cambia el tablero añade una ficha nueva en una casilla vacía: un 2 en 9 de cada 10 ocasiones y un 4 en 1 de cada 10. Si el movimiento no cambia nada, no aparece ficha.  
│ Al llegar a 2048 sale una pantalla de victoria: `w` para continuar jugando o `a` para abandonar.  
│ La partida termina con "HAS PERDIDO" cuando no quedan casillas vacías ni fusiones posibles, o con "HAS ABANDONADO" si se abandona desde la pantalla de victoria mientras aún quedan movimientos posibles. Si el tablero ya no tiene movimientos, se muestra "HAS PERDIDO" aunque se abandone.  

## Cómo ejecutarlo

Necesitas un JDK de Java 8 o superior.

```
javac G2048.java
java G2048
```

También puedes abrir el archivo en Eclipse (u otro IDE) y ejecutar la clase `G2048`.

## Ejemplo de partida

Salida real del programa. Al empezar, con dos fichas:

```
            puntuacion: 0000000

 ______  ______  ______  ______ 
|      ||      ||      ||      |
|      ||   2  ||      ||      |
|______||______||______||______|
 ______  ______  ______  ______ 
|      ||      ||      ||      |
|      ||      ||      ||      |
|______||______||______||______|
 ______  ______  ______  ______ 
|      ||      ||      ||      |
|      ||   2  ||      ||      |
|______||______||______||______|
 ______  ______  ______  ______ 
|      ||      ||      ||      |
|      ||      ||      ||      |
|______||______||______||______|
W,A,S,D para mover ENTER para confirmar
```

Unos movimientos después, con fusiones ya hechas:

```
            puntuacion: 0000048

 ______  ______  ______  ______ 
|      ||      ||      ||      |
|      ||      ||      ||   4  |
|______||______||______||______|
 ______  ______  ______  ______ 
|      ||      ||      ||      |
|      ||      ||      ||   2  |
|______||______||______||______|
 ______  ______  ______  ______ 
|      ||      ||      ||      |
|      ||      ||      ||      |
|______||______||______||______|
 ______  ______  ______  ______ 
|      ||      ||      ||      |
|      ||      ||   2  ||  16  |
|______||______||______||______|
W,A,S,D para mover ENTER para confirmar
```

Una partida que termina sin movimientos posibles:

```
            puntuacion: 0000980

 ______  ______  ______  ______ 
|      ||      ||      ||      |
|   4  ||  16  ||   4  ||   2  |
|______||______||______||______|
 ______  ______  ______  ______ 
|      ||      ||      ||      |
|   2  ||   4  ||   2  ||   8  |
|______||______||______||______|
 ______  ______  ______  ______ 
|      ||      ||      ||      |
|  16  ||  128 ||  32  ||   2  |
|______||______||______||______|
 ______  ______  ______  ______ 
|      ||      ||      ||      |
|   2  ||   8  ||   2  ||   4  |
|______||______||______||______|

         HAS PERDIDO
```

Y la pantalla que aparece al crear la ficha 2048:

```
      HAS GANADO
     CONTINUAR (W)
     ABANDONAR (A)
```

## Cómo funciona

### El tablero

El tablero es una matriz de 4x4 de enteros. Un `0` es una casilla vacía y cualquier otro valor es una ficha.

### Una sola dirección y un tablero que gira

El método `movimiento` solo sabe mover **hacia arriba**. Para las otras tres direcciones, gira el tablero en sentido horario, aplica el mismo movimiento y lo devuelve a su posición:

| Tecla | Giros de 90° antes de mover | Giros para volver |
|---|---|---|
| `w` | 0 | 0 |
| `a` | 1 | 3 |
| `s` | 2 | 2 |
| `d` | 3 | 1 |

El número de giros para volver es `4 - giros` o `(giros-4)*-1` . `girarTablero` copia el tablero en una matriz auxiliar y coloca cada casilla en su nueva posición.

### Fundir y compactar una columna

Con el tablero girado, el movimiento se aplica columna a columna, en dos fases:

1. **Fusiones.** Se recorre la columna de arriba abajo saltando los huecos. Si una ficha es igual a la siguiente (aunque haya casillas vacías entre las dos), se duplica, la otra se vacía y se suma el resultado a la puntuación. Este recorrido se hace dos veces, porque una columna de cuatro casillas admite como máximo dos fusiones, y la segunda pasada continúa justo detrás de la primera fusión, de modo que una ficha recién creada no vuelve a fundirse.
2. **Compactar.** Se empujan las fichas hacia arriba para cerrar los huecos.

Dos ejemplos de una fila hacia la izquierda:

```
2 2 2 2   ->  4 0 2 2   ->  4 0 4 0   ->  4 4 0 0
2 4 4 8   ->  2 8 0 8   ->  (sin más fusiones)  ->  2 8 8 0
```

`movimiento` devuelve los puntos conseguidos con las fusiones.

### Saber si la partida ha terminado

`partidaTerminada` primero comprueba si hay alguna casilla vacía: si la hay, la partida continúa. Si el tablero está lleno, hace una copia y prueba los cuatro movimientos sobre ella. Con el tablero lleno, solo una fusión puede mover algo, así que si alguno devuelve puntos, la partida sigue.

### Ficha nueva

`nuevoNumero` cuenta las casillas vacías, elige al azar un número entre 0 y ese total menos uno y recorre el tablero hasta llegar a esa casilla vacía. Así todas tienen la misma probabilidad. Después coloca un 2 o, una de cada diez veces, un 4.

### Victoria y abandono

Al terminar cada movimiento, `victoriaContinua` comprueba si hay una ficha de 2048 o más y si el jugador aún no ha elegido continuar. En ese caso muestra la pantalla de victoria y lee la elección. Dos banderas compartidas permiten comunicar el resultado a `game`: `meta` recuerda que el jugador ya decidió continuar, para no volver a preguntar, y `estado` indica si la partida sigue, se ha perdido o se ha abandonado.

## Estructura del código

| Método | Qué hace |
|---|---|
| `game` | Bucle principal de la partida |
| `victoriaContinua` | Muestra la pantalla de victoria y lee si se continúa o se abandona |
| `arraysAux` | Devuelve una copia independiente de un tablero |
| `arraysIguales` | Compara dos tableros casilla a casilla |
| `girarTablero` | Gira el tablero 90° tantas veces como se indique |
| `movimiento` | Gira, funde y compacta hacia arriba, devuelve los puntos y vuelve a girar |
| `partidaTerminada` | Comprueba si queda algún movimiento posible |
| `mostrarTablero` | Dibuja el tablero, la puntuación y el mensaje de estado |
| `nuevoNumero` | Añade un 2 o un 4 en una casilla vacía al azar |
| `imput` | Lee la tecla y la valida |

Los métodos que calculan (`arraysAux`, `arraysIguales`, `girarTablero`, `movimiento`, `partidaTerminada` y `nuevoNumero`) no escriben nada por pantalla ni leen del teclado. Solo `game`, `victoriaContinua`, `mostrarTablero` e `imput` hablan con el usuario.

## Limitaciones y próximos pasos

│ Cada ejecución es una sola partida: no hay menú, no se puede jugar otra vez sin volver a lanzar el programa y no se guardan récords.  
│ Solo se aceptan teclas en minúscula y el programa no avisa cuando rechaza una entrada.  
│ `mostrarTablero` solo contempla fichas de hasta cuatro cifras. Con una ficha de cinco cifras (a partir de 16384, solo posible si se continúa después de ganar) se mostraría `null`.  
│ `victoriaContinua` muestra pantalla, lee del teclado y decide, así que la lógica de la partida no queda del todo separada de la interfaz.  
│ Las tres ramas que fusionan fichas con huecos de por medio se podrían evitar compactando la columna antes de fundir.  
│ Se crea un `Scanner` nuevo en cada lectura; lo correcto sería uno solo compartido.  
│ Dos banderas compartidas mediante arrays de un elemento: con una arquitectura distinta no harían falta.  
│ Faltan pruebas automáticas del movimiento y del fin de partida.  
│ Versión con interfaz gráfica reutilizando la lógica.  

## Conceptos, recursos y aprendizajes incorporados

Este apartado recoge tanto recursos de Java que ya conocía pero no he puesto en práctica en proyectos anteriores como nuevos conocimientos adquiridos durante su desarrollo. En los siguientes proyectos incluiré únicamente aquellos conceptos que no haya aplicado anteriormente.

### Importaciones y librerías

│ **`java.util.Random`**: `nextInt(límite)` para elegir una casilla vacía al azar y para decidir si la ficha nueva es un 2 o un 4.  

### Fundamentos de Java

│ **Matrices (arrays bidimensionales)**: el tablero (`int[][]`) y su representación en texto (`String[][]`), recorridos con bucles anidados.  
│ **Copia de matrices elemento a elemento**: `arraysAux` crea una matriz nueva en lugar de copiar la referencia, para poder comparar el tablero antes y después de mover.  
│ **`switch` sobre `String`**: traducir la tecla pulsada al número de giros, y decidir qué hacer en la pantalla de victoria.  
│ **Expresiones regulares** (`String.matches`): validar la entrada con `[wasd]`.  
│ **Formato de cadenas** (`String.format("%07d", ...)`): puntuación con ceros a la izquierda.  
│ **Arrays de un elemento como variables compartidas**: `meta` y `estado` se pueden consultar y modificar desde varios métodos sin devolverlos.  
│ **Evaluación en cortocircuito (`||`, `&&`)**: en la condición del bucle principal, el orden de los operandos decide si se muestra la pantalla de victoria.  

### Algoritmos y técnicas de programación

│ **Reducción del problema por transformación**: en lugar de programar las cuatro direcciones, se programa una y se gira el tablero.  
│ **Rotación de una matriz 90°**: reasignación de índices a una matriz auxiliar.  
│ **Fusión de fichas por pasadas y compactación**: recorrido de cada columna saltando huecos y, después, empuje de las fichas.  
│ **Simulación sobre copias**: comprobar el fin de partida y si un movimiento ha cambiado el tablero sin tener que deshacer nada.  
│ **Selección uniforme de una casilla libre**: contar las vacías, elegir un índice al azar y recorrer hasta llegar a ella.  
│ **Probabilidad con enteros**: `nextInt(10) == 0` para obtener un 10 % de fichas de valor 4.  
│ **Acumulador**: la puntuación suma los puntos de cada fusión.  

### Decisiones de implementación

#### Una dirección y rotación del tablero

En la primera versión de `movimiento` intenté que una sola lógica sirviera para las cuatro direcciones sin girar nada. Para ello usaba variables que se inicializaban en la esquina por la que empezaba cada dirección, y los bucles avanzaban con un incremento (`i += d`) que valía 1 o -1 y se detenían con un rango (`i > -1 && i < 4`).

Esa solución modular se complicó hasta resultar, en la práctica, una lógica distinta para cada movimiento. Di un paso atrás y replanteé el problema: hice que una sola dirección funcionara bien y giré el tablero para que las demás pudieran usar esa misma lógica.

#### Banderas compartidas con arrays de un elemento

Utilizo arrays de un solo elemento (`meta` y `estado`) como banderas que se pueden editar y consultar desde distintos métodos sin necesidad de devolver el valor. No me gusta mucho usar los arrays de esta forma, porque me da la sensación de que es la solución fácil y de que podría no hacer falta con una arquitectura mejor planteada. Aun así, de vez en cuando me resulta una solución bastante útil.

#### Simular sobre una copia del tablero

Para comprobar el resultado de futuros cambios en el estado de la partida, me gusta trabajar con una copia del tablero cuando la simulación no tiene mucha profundidad. Me evita tener que reconstruir el tablero deshaciendo los movimientos simulados, tanto para saber si un movimiento lo ha cambiado como para saber si cualquier movimiento deja de ser posible.

#### Cómo evolucionó `girarTablero`

Empecé con cuatro bucles `for` distintos, uno por cada columna, y después los compacté en un único bucle padre con otro anidado.

### Dificultades y reflexión personal

La mayor dificultad de este proyecto fue plantear el movimiento. La primera versión intentaba cubrir todas las direcciones con variables que dependían de la esquina de partida, y cada nueva dirección complicaba más el código. Cuando vi que cada movimiento acababa necesitando su propia lógica, me di cuenta de que había que cambiar el planteamiento en lugar de seguir parcheándolo.

### Metodología de aprendizaje y uso de IA

Utilizo IA generativa como herramienta de aprendizaje y orientación durante el desarrollo de mis proyectos.

Su función consiste en proporcionarme los requisitos del programa y explicarme los conceptos teóricos necesarios para que posteriormente pueda aplicarlos por mi cuenta.

Tiene expresamente prohibido proporcionarme código, soluciones de implementación o correcciones directas.

Cuando me encuentro atascado en una fase avanzada del proyecto, le proporciono mi código para que me ayude a comprender los conceptos relacionados con los errores que estoy cometiendo. En el caso de errores más sencillos, como el uso de una variable incorrecta, únicamente debe señalar el fallo sin explicarme cómo corregirlo.

El objetivo de esta metodología es desarrollar mi autonomía, razonamiento lógico y capacidad de resolución de problemas, utilizando IA como herramienta educativa y no como sustituto de la programación.

**Sobre la redacción de este README.** Las explicaciones técnicas del código se basan en el propio código del proyecto, y para redactarlas se ha utilizado IA, que elaboró el borrador inicial a partir de mi código y que yo he revisado y adaptado. Las aportaciones personales, como las decisiones de implementación, las dificultades y las reflexiones, son mías y nacen de mi experiencia durante el desarrollo.

**Modelos utilizados:** Claude (Sonnet 5.5).

## Autor

Código original del autor.

Miguel Sousa Da Silva, estudiante de 1º de DAM a fecha de publicación. 05/12/2026. GitHub: [miguelsousadasilva](https://github.com/miguelsousadasilva)
