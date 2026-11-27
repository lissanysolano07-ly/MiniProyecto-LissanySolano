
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
  // =====================================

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
  // =====================================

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
  // =====================================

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
