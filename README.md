# Mini Proyecto: Higher Order Functions en Criptografía

**Asignatura:** Programación Funcional y Reactiva  
**Lenguaje:** Scala  
**Autora:** Lissany Solano  
**Entrega:** Semana 8

---

## 1. Objetivos

- Aplicar funciones de orden superior (*Higher Order Functions*).
- Utilizar funciones como parámetros para implementar diferentes estrategias de cifrado.
- Transformar colecciones inmutables mediante `map`.
- Validar datos y controlar excepciones.

## 2. Descripción del trabajo

Se desarrolla un motor de cifrado que recibe una función de transformación como parámetro y la aplica a cada carácter del mensaje.

### 2.1 Cifrado César (desplazamiento)

Desplaza las letras del alfabeto según una clave entera.

```text
E(x, k) = (pos(x) + k) mod 26
```

Para descifrar se utiliza la clave con signo contrario.

### 2.2 Cifrado XOR (lógico)

Realiza una operación lógica entre el código ASCII de un carácter y la clave.

```text
E(x, k) = ASCII(x) ^ k
```

En Scala se utiliza el operador `^`. Aplicar dos veces la misma clave recupera el mensaje original.

### 2.3 Manejo de excepciones

Se controlan mensajes vacíos o nulos, claves fuera del rango permitido y caracteres no soportados. Se utiliza `require` para validar y `try/catch` para capturar las excepciones.

## 3. Estructura del proyecto

```text
MiniProyecto-LissanySolano/
├── Criptografia.scala
├── README.md
└── capturas/
    ├── cifrado_descifrado.png
    └── manejo_errores.png
```

## 4. Implementación

```scala

object Criptografia extends App {

  // Funcion de orden superior que recibe otra funcion como parametro
  def procesarMensaje(mensaje: String, clave: Int,
                      cifrado: (Char, Int) => Char): String = {

    // Intenta ejecutar el codigo y controlar posibles errores
    try {

      // Verifica que el mensaje no sea nulo ni este vacio
      require(mensaje != null && mensaje.nonEmpty,
        "El mensaje no puede estar vacio o ser nulo")

      // Transforma cada caracter utilizando la funcion de cifrado
      mensaje.map(c => cifrado(c, clave))

    } catch {

      // Captura la excepcion cuando una validacion no se cumple
      case e: IllegalArgumentException =>

        // Muestra el mensaje del error
        println("Error: " + e.getMessage)

        // Retorna una cadena vacia si ocurre un error
        ""
    }
  }

  // Funcion lambda para el cifrado Cesar
  val cesar = (c: Char, k: Int) => {

    // Valida que la clave este dentro del rango permitido
    require(k >= -25 && k <= 25, "Clave Cesar invalida")

    // Verifica que el caracter sea una letra mayuscula
    require(c >= 'A' && c <= 'Z',
      "Caracter no soportado por Cesar")

    // Desplaza la letra segun la clave y la mantiene dentro del alfabeto
    // floorMod permite trabajar tambien con claves negativas
    ('A' + Math.floorMod(c - 'A' + k, 26)).toChar
  }

  // Funcion lambda para el cifrado XOR
  val xor = (c: Char, k: Int) => {

    // Valida que la clave este entre 0 y 127
    require(k >= 0 && k <= 127, "Clave XOR invalida")

    // Comprueba que el caracter pertenezca al codigo ASCII
    require(c.toInt <= 127,
      "Caracter no soportado por XOR")

    // Convierte el caracter a entero, aplica XOR y retorna un caracter
    (c.toInt ^ k).toChar
  }

  // =====================================
  // PRUEBA 1: CIFRADO CESAR

  println("----- CIFRADO CESAR -----")

  // Almacena el mensaje original
  val mensajeCesar = "FUNCIONAL"

  // Cifra el mensaje desplazando cada letra 3 posiciones
  val cifradoCesar = procesarMensaje(mensajeCesar, 3, cesar)

  // Descifra el mensaje utilizando la clave negativa
  val descifradoCesar = procesarMensaje(cifradoCesar, -3, cesar)

  // Muestra los resultados del metodo Cesar
  println("Mensaje original: " + mensajeCesar)
  println("Mensaje cifrado: " + cifradoCesar)
  println("Mensaje descifrado: " + descifradoCesar)

  // =====================================
  // PRUEBA 2: CIFRADO XOR


  println("\n----- CIFRADO XOR -----")

  // Almacena el mensaje original
  val mensajeXor = "scala"

  // Cifra el mensaje aplicando XOR con la clave 5
  val cifradoXor = procesarMensaje(mensajeXor, 5, xor)

  // Recupera el mensaje original utilizando la misma clave
  val descifradoXor = procesarMensaje(cifradoXor, 5, xor)

  // Muestra los resultados del metodo XOR
  println("Mensaje original: " + mensajeXor)
  println("Mensaje cifrado: " + cifradoXor)
  println("Mensaje descifrado: " + descifradoXor)

  // =====================================
  // PRUEBA 3: MANEJO DE ERRORES

  println("\n----- MANEJO DE ERRORES -----")

  // Prueba con un mensaje vacio
  procesarMensaje("", 3, cesar)

  // Prueba con una clave Cesar fuera del rango permitido
  procesarMensaje("HOLA", 100, cesar)

  // Prueba con un caracter especial no soportado
  procesarMensaje("HOLA@", 3, cesar)

  // Prueba con una clave XOR invalida
  procesarMensaje("scala", 200, xor)

  // Prueba con un mensaje nulo
  procesarMensaje(null, 3, cesar)
}

```

## 5. Ejecución


Resultados observados en IntelliJ IDEA:

```text
----- CIFRADO CESAR -----
Mensaje original: FUNCIONAL
Mensaje cifrado: IXQFLRQDO
Mensaje descifrado: FUNCIONAL

----- CIFRADO XOR -----
Mensaje original: scala
Mensaje cifrado: vfdid
Mensaje descifrado: scala
```

![Captura](captura/captura.png)

## 6. Resultados

### 6.1 Caso César

| Operación | Entrada | Clave | Resultado |
|---|---|---|---|
| Cifrar | FUNCIONAL | 3 | IXQFLRQDO |
| Descifrar | IXQFLRQDO | -3 | FUNCIONAL |

Ejemplo teórico con `AD` y clave 1:

- A: (0 + 1) mod 26 = 1 → B.
- D: (3 + 1) mod 26 = 4 → E.
- Resultado: `BE`.

### 6.2 Caso XOR

| Carácter | ASCII | Cálculo | Resultado ASCII | Cifrado |
|---|---:|---|---:|---|
| s | 115 | 115 ⊕ 5 | 118 | v |
| c | 99 | 99 ⊕ 5 | 102 | f |
| a | 97 | 97 ⊕ 5 | 100 | d |
| l | 108 | 108 ⊕ 5 | 105 | i |
| a | 97 | 97 ⊕ 5 | 100 | d |

Detalle de la primera letra:

```text
s   = 115 = 0111 0011
5   =       0000 0101
XOR =       0111 0110 = 118 = v
```

El mensaje cifrado es `vfdid`. Al aplicar nuevamente la clave 5 se obtiene `scala`.

### 6.3 Manejo de errores

| Prueba | Excepción | Mensaje esperado |
|---|---|---|
| Mensaje vacío | IllegalArgumentException | El mensaje no puede estar vacio o ser nulo |
| César, clave 100 | IllegalArgumentException | Clave Cesar invalida |
| HOLA@ | IllegalArgumentException | Caracter no soportado por Cesar |
| XOR, clave 200 | IllegalArgumentException | Clave XOR invalida |
| Mensaje nulo | IllegalArgumentException | El mensaje no puede estar vacio o ser nulo |

Se estableció el rango de -25 a 25 para César y de 0 a 127 para XOR. César admite letras mayúsculas y XOR caracteres ASCII.

### 6.4 Salida esperada del manejo de errores

```text
----- MANEJO DE ERRORES -----
Error: requirement failed: El mensaje no puede estar vacio o ser nulo
Error: requirement failed: Clave Cesar invalida
Error: requirement failed: Caracter no soportado por Cesar
Error: requirement failed: Clave XOR invalida
Error: requirement failed: El mensaje no puede estar vacio o ser nulo
```

## 7. Preguntas para reflexionar

**¿Por qué el método XOR es su propia función inversa utilizando el mismo operador `^`, mientras que César requiere invertir el signo de la clave?**

Porque aplicar XOR dos veces con la misma clave recupera el valor inicial: `(a ⊕ k) ⊕ k = a`. En César se necesita un desplazamiento contrario para regresar a la posición original.

**¿Qué ventajas ofrece el uso de `map` sobre un bucle `for` tradicional en este contexto?**

`map` permite transformar cada carácter directamente, sin utilizar índices ni variables mutables. Genera un nuevo mensaje sin modificar el original y facilita reutilizar diferentes funciones de cifrado.

**¿Cómo ayuda el tipado estático a prevenir errores al pasar funciones como argumentos?**

El compilador comprueba que la función recibida sea compatible con `(Char, Int) => Char`, evitando errores de tipos antes de ejecutar el programa.

## 8. Conclusiones

- Las funciones de orden superior permiten reutilizar un mismo motor con distintas estrategias de cifrado.
- `map` facilita la transformación de caracteres respetando la inmutabilidad.
- `require` y `try/catch` permiten controlar entradas inválidas de forma sencilla.
- Los métodos César y XOR permiten comprender aplicaciones básicas de la programación funcional en criptografía.


