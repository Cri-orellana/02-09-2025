
import java.time.format.DateTimeFormatter
import java.util.Date

open class Entrada (val id: String,val lugar: String, val precio: Int, val fecha: DateTimeFormatter){

    open fun mostrarDetalle(): String{
        return  "Entrada ID:$id Lugar:$lugar valor:$precio Fecha:$fecha"
    }

    class EntradaGeneral(id: String,lugar: String,precio: Int,fecha: DateTimeFormatter, val tipo: String): Entrada(id,lugar,precio,fecha){

        override fun mostrarDetalle(): String {
            return "Entrada General: ID:$id Lugar:$lugar valor:$precio Fecha:$fecha Tipo:$tipo"
        }
    }

    class EntradaVip(id: String,lugar: String,precio: Int,fecha: DateTimeFormatter,val beneficiosExtra: Double): Entrada(id,lugar,precio,fecha){

        override fun mostrarDetalle(): String {
            return "Entrada VIP: ID:$id Lugar:$lugar valor:$precio Fecha:$fecha Descuento:$beneficiosExtra"
        }
    }


}