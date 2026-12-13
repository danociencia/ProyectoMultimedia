package com.example.spookbites.datos

import com.example.spookbites.model.Relato
import com.example.spookbites.model.TipoRelato

object RelatoRepository {

    private val relatosComunidad = listOf(
        Relato(
            id = "c1",
            titulo = "La puerta del sótano",
            autor = "Reddit",
            tipo = TipoRelato.RELATO,
            views = 10102,
            likes = 210,
            texto = "Mi abuela cerraba la puerta del sótano con llave todas las noches. " +
                    "Decía que era por la humedad, que no subiera el frío. Yo tenía ocho años y me lo creía todo. \n" +
                    "Cuando murió, heredamos la casa. La primera noche dejé la puerta abierta por pura costumbre de no hacer caso a nadie \n" +
                    "A las tres de la mañana oí pasos subiendo la escalera. Despacio. Y después, una voz que no era la de mi abuela, diciendo mi nombre como si llevara años esperando poder hacerlo."
        ),
        Relato(
            id = "c2",
            titulo = "El último hombre",
            autor = "Clásico",
            tipo = TipoRelato.RELATOCORTO,
            views = 32100,
            likes = 652,
            texto = "El último hombre sobre la Tierra estaba sentado solo en una habitación. \nEntonces llamaron a la puerta."
        ),
        Relato(
            id = "c3",
            titulo = "El espejo",
            autor = "Clásico",
            tipo = TipoRelato.RELATOCORTO,
            views = 25012,
            likes = 341,
            texto = "Siempre me sorprendió que mi perro me mirase fijamente. \nHasta que me di cuenta de que miraba justo detrás de mí."
        ),
        Relato(
            id = "c4",
            titulo = "Nota de voz",
            autor = "Reddit",
            tipo = TipoRelato.RELATO,
            views = 5611,
            likes = 52,
            texto = "A las 3:14 me llegó una nota de voz. El remitente era mi propio número.\n" +
                    "Pensé que era un fallo de la compañía, pero la escuché igual. Era mi voz, susurrando muy bajito: «No enciendas la luz. Está en la habitación contigo».\n" +
                    "No la encendí. Me quedé quieta hasta que amaneció. Cuando por fin miré el móvil, había una segunda nota de voz, enviada a las 3:15. Solo se oía una respiración que no era la mía, y luego mi voz otra vez: «Bien hecho»."
        ),
        Relato(
            id = "c5",
            titulo = "El vecino del cuarto",
            autor = "Reddit",
            tipo = TipoRelato.RELATO,
            views = 3213,
            likes = 24,
            texto = "Cada noche, a la misma hora, alguien da tres golpes en el techo de mi piso. Siempre tres. Siempre a las doce y cuarto.\n" +
                    "Al final subí a quejarme. Llamé al timbre del cuarto varias veces, pero nadie abrió. Bajé a hablar con el portero y le conté lo de los golpes.\n" +
                    "Me miró raro y me dijo que eso era imposible. El edificio solo tiene tres plantas. Esa noche los golpes no vinieron del techo. Vinieron desde dentro del armario."
        )
    )

    private val misRelatos = mutableListOf(
        Relato(
            titulo = "La última visita",
            autor = "Dano",
            tipo = TipoRelato.RELATO,
            views = 120,
            likes = 15,
            texto = "Todos los domingos visito a mi abuelo en la residencia. Siempre me pregunta por la familia y yo siempre le digo que estamos bien.\n" +
                    "Este domingo la enfermera me paró en la puerta. Me dijo que mi abuelo murió hace tres semanas, y que llevaba tres semanas viéndome hablar solo en su habitación."
        ),
        Relato(
            titulo = "Insomnio",
            autor = "Dano",
            tipo = TipoRelato.RELATOCORTO,
            views = 80,
            likes = 9,
            texto = "Por fin he dejado de oír la respiración debajo de mi cama. Ahora la oigo encima."
        )
    )

    fun getRelatosComunidad(): List<Relato> = relatosComunidad

    fun getRelatos(): List<Relato> = misRelatos.toList()

    fun getRelatoById(id: String): Relato? = misRelatos.find { it.id == id }

    fun addRelato(relato: Relato) {
        misRelatos.add(relato)
    }

    fun updateRelato(relato: Relato) {
        val index = misRelatos.indexOfFirst { it.id == relato.id }
        if (index != -1) {
            misRelatos[index] = relato
        }
    }

    fun deleteRelato(id: String) {
        misRelatos.removeAll { it.id == id }
    }
}