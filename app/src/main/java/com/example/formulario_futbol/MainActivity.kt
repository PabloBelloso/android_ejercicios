package com.example.formulario_futbol

import android.os.Bundle
import android.widget.* // Importa los widgets que usaremos: EditText, Spinner, CheckBox, etc.
import androidx.appcompat.app.AppCompatActivity // Importa la clase base de las actividades modernas

// Clase principal de la pantalla (actividad)
class MainActivity : AppCompatActivity() {

    // Método que se ejecuta automáticamente cuando se crea la actividad
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Asocia el diseño XML (activity_main.xml) con este archivo Kotlin
        // Esto le dice al sistema: “usa este layout para mostrar la pantalla”
        setContentView(R.layout.activity_main)

        // ===============================
        // 🔹 VINCULACIÓN DE LOS ELEMENTOS
        // ===============================

        // Con findViewById() obtenemos las referencias de los elementos del XML
        // para poder usarlos desde Kotlin (leer datos, cambiar texto, etc.)
        val etNombre = findViewById<EditText>(R.id.etNombre)          // Campo de texto para el nombre
        val etApellidos = findViewById<EditText>(R.id.etApellidos)    // Campo de texto para los apellidos
        val pickerEdad = findViewById<NumberPicker>(R.id.pickerEdad)  // Selector numérico para la edad
        val spPosicion = findViewById<Spinner>(R.id.spPosicion)       // Menú desplegable (spinner) de posición
        val cbSeguro = findViewById<CheckBox>(R.id.cbSeguro)          // Casilla para indicar si paga seguro
        val btnEnviar = findViewById<Button>(R.id.btnEnviar)          // Botón para enviar la información
        val tvResumen = findViewById<TextView>(R.id.tvResumen)        // Texto donde se mostrará el resumen

        // =======================================
        // 🔹 CONFIGURACIÓN DEL NUMBER PICKER (edad)
        // =======================================

        // Definimos los valores mínimo y máximo para la edad
        pickerEdad.minValue = 14   // Edad mínima permitida
        pickerEdad.maxValue = 18   // Edad máxima permitida
        // El usuario solo podrá seleccionar entre 14 y 18 años

        // ======================================
        // 🔹 CONFIGURACIÓN DEL SPINNER (posición)
        // ======================================

        // Creamos un array con las posiciones disponibles
        val posiciones = arrayOf("Delantero", "Centrocampista", "Defensa", "Portero")

        // Creamos un adaptador que “rellena” el Spinner con esas opciones
        // android.R.layout.simple_spinner_item -> diseño simple para cada opción
        val adaptador = ArrayAdapter(this, android.R.layout.simple_spinner_item, posiciones)

        // Define cómo se mostrará el menú desplegable al abrirlo
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        // Asignamos el adaptador al Spinner para que muestre las posiciones
        spPosicion.adapter = adaptador

        // =====================================
        // 🔹 CONFIGURACIÓN DEL BOTÓN "ENVIAR"
        // =====================================

        // Establecemos lo que ocurre cuando el usuario pulsa el botón
        btnEnviar.setOnClickListener {

            // Obtenemos los valores introducidos o seleccionados por el usuario

            // text.toString() convierte el contenido del EditText a texto normal
            val nombre = etNombre.text.toString()
            val apellidos = etApellidos.text.toString()

            // pickerEdad.value obtiene el número seleccionado
            val edad = pickerEdad.value

            // spPosicion.selectedItem.toString() obtiene la posición elegida
            val posicion = spPosicion.selectedItem.toString()

            // cbSeguro.isChecked devuelve true si el CheckBox está marcado
            val pagaSeguro = if (cbSeguro.isChecked) "Sí" else "No"

            // ===========================
            // 🔹 CREACIÓN DEL RESUMEN FINAL
            // ===========================

            // Creamos un texto con toda la información
            val resumen = """
                --- FICHA DEL JUGADOR ---
                Nombre: $nombre
                Apellidos: $apellidos
                Edad: $edad años
                Posición: $posicion
                Paga seguro médico: $pagaSeguro
            """.trimIndent() // trimIndent elimina espacios innecesarios del principio

            // Mostramos el texto en el TextView de la parte inferior
            tvResumen.text = resumen

            // Opcional: también podríamos mostrar un mensaje corto emergente (Toast)
            // Toast.makeText(this, "Ficha registrada correctamente", Toast.LENGTH_SHORT).show()
        }
    }
}
