fun main() {

    var inventario = mutableMapOf<String, Int>(
        "laptop" to 15,
        "mouse" to 20,
        "teclado" to 15,
        "monitor" to 20,
        "webcam" to 10
    )

    //RECORRE LA LISTA
    for ((productos, stock) in inventario) {
        println("Producto: $productos - Stock: $stock")
    }

    //Declarar variable compra como false
    var comprafinalizada = false

    //Inicio de while
    while (comprafinalizada == false) {

        println("Seleccione un producto: ")
        val producto = readln().trim().lowercase()

        if (producto in inventario) {
            println("Ingrese cantidad que desea del producto: $producto")

            //TryCatch para validación de números
            try {
                val cantidad = readln().toInt()
                if (cantidad != null) {
                    val stockdisp = inventario[producto]!!

                    if (cantidad > stockdisp) {
                        println("No hay suficiente stock, solo quedan $stockdisp unidades.")
                    } else {
                        //RESTAR EL STOCK Y ACTUALIZAR
                        inventario[producto] = stockdisp - cantidad
                        println("Compra realizada con exito")
                    }
                }
                println("Desea seguir comprando?:")
                val opcion = readln().trim().lowercase()

                if (opcion == "no") {
                    println("Gracias por comprar :D")
                    comprafinalizada = true
                }
            }catch (e: Exception) {
                println("Error: Número no valido!!")
            }

        }else {
            println("Producto no existente. Elija un producto de la lista")
            }
        }

    //ANALISIS DE INVENTARIO
    for ((productos, stock) in inventario) {
        println("====================================================0")
        println("ANALISIS INVENTARIO")
        println("====================================================0")
        when {
            stock == 0 -> println("Alerta: $productos esta agotado")
            stock in 1..5 -> println("Aviso: El stock del producto $productos es bajo. Quedan $stock disponibles")
        else -> println("Inventario OK: $productos tiene $stock en stock.")
        }

    }
}
