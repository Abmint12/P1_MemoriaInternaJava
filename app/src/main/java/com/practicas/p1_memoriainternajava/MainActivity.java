package com.practicas.p1_memoriainternajava;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import java.io.*;

public class MainActivity extends AppCompatActivity {

    private final String NOMBRE_ARCHIVO = "miArchivo.txt";   // Actividad 1 y 2
    private final String ARCHIVO_JSON = "datos.json";         // Actividad 3
    private final String ARCHIVO_LOG = "log.txt";             // Actividad 4

    EditText etContenido;
    TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etContenido = findViewById(R.id.etContenido);
        tvResultado = findViewById(R.id.tvResultado);

        // ------------------ BOTONES NORMALES ------------------
        findViewById(R.id.btnGuardar).setOnClickListener(v -> {
            guardarArchivo();
            escribirLog("Presionó botón Guardar");
        });

        findViewById(R.id.btnLeer).setOnClickListener(v -> {
            leerArchivo();
            escribirLog("Presionó botón Leer");
        });

        findViewById(R.id.btnEliminar).setOnClickListener(v -> {
            eliminarArchivo();
            escribirLog("Presionó botón Eliminar");
        });

        // ------------------ BOTONES DE JSON ------------------
        findViewById(R.id.btnGuardarJSON).setOnClickListener(v -> {
            guardarJSON();
            escribirLog("Presionó botón Guardar JSON");
        });

        findViewById(R.id.btnLeerJSON).setOnClickListener(v -> {
            leerJSON();
            escribirLog("Presionó botón Leer JSON");
        });
    }

    // --------------------------------------------------
    // ACTIVIDAD 1: GUARDAR TEXTO (miArchivo.txt)
    // --------------------------------------------------
    private void guardarArchivo() {
        String texto = etContenido.getText().toString();

        try {
            FileOutputStream fos = openFileOutput(NOMBRE_ARCHIVO, MODE_PRIVATE);
            fos.write(texto.getBytes());
            fos.close();
            Toast.makeText(this, "Archivo guardado", Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show();
        }
    }

    // --------------------------------------------------
    // ACTIVIDAD 2: VERIFICAR EXISTENCIA + LEER
    // --------------------------------------------------
    private void leerArchivo() {

        boolean existe = false;
        for (String archivo : fileList()) {
            if (archivo.equals(NOMBRE_ARCHIVO)) {
                existe = true;
                break;
            }
        }

        if (!existe) {
            Toast.makeText(this, "No hay archivo todavía", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            FileInputStream fis = openFileInput(NOMBRE_ARCHIVO);
            BufferedReader reader = new BufferedReader(new InputStreamReader(fis));

            StringBuilder contenido = new StringBuilder();
            String linea;

            while ((linea = reader.readLine()) != null) {
                contenido.append(linea).append("\n");
            }

            tvResultado.setText(contenido.toString());

            reader.close();
            fis.close();

        } catch (Exception e) {
            Toast.makeText(this, "Error al leer", Toast.LENGTH_SHORT).show();
        }
    }

    // --------------------------------------------------
    // ACTIVIDAD 1: ELIMINAR ARCHIVO
    // --------------------------------------------------
    private void eliminarArchivo() {

        File archivo = new File(getFilesDir(), NOMBRE_ARCHIVO);

        if (archivo.exists()) {
            archivo.delete();
            Toast.makeText(this, "Archivo eliminado", Toast.LENGTH_SHORT).show();
            tvResultado.setText("");
        } else {
            Toast.makeText(this, "No existe archivo", Toast.LENGTH_SHORT).show();
        }
    }

    // --------------------------------------------------
    // ACTIVIDAD 3: GUARDAR JSON SENCILLO
    // --------------------------------------------------
    private void guardarJSON() {
        String json = "{\"nombre\":\"juan\",\"edad\":20}";

        try {
            FileOutputStream fos = openFileOutput(ARCHIVO_JSON, MODE_PRIVATE);
            fos.write(json.getBytes());
            fos.close();
            Toast.makeText(this, "JSON guardado", Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            Toast.makeText(this, "Error al guardar JSON", Toast.LENGTH_SHORT).show();
        }
    }

    // --------------------------------------------------
    // ACTIVIDAD 3: LEER JSON Y MOSTRARLO
    // --------------------------------------------------
    private void leerJSON() {

        boolean existe = false;
        for (String archivo : fileList()) {
            if (archivo.equals(ARCHIVO_JSON)) {
                existe = true;
                break;
            }
        }

        if (!existe) {
            Toast.makeText(this, "No hay JSON guardado todavía", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            FileInputStream fis = openFileInput(ARCHIVO_JSON);
            BufferedReader reader = new BufferedReader(new InputStreamReader(fis));

            StringBuilder contenido = new StringBuilder();
            String linea;

            while ((linea = reader.readLine()) != null) {
                contenido.append(linea).append("\n");
            }

            tvResultado.setText(contenido.toString());  // <-- AQUÍ SE MUESTRA EN LA APP

            reader.close();
            fis.close();

        } catch (Exception e) {
            Toast.makeText(this, "Error al leer JSON", Toast.LENGTH_SHORT).show();
        }
    }

    // --------------------------------------------------
    // ACTIVIDAD 4: LOG interno (log.txt)
    // --------------------------------------------------
    private void escribirLog(String mensaje) {
        try {
            String fecha = new java.util.Date().toString();
            String linea = fecha + " → " + mensaje + "\n";

            FileOutputStream fos = openFileOutput(ARCHIVO_LOG, MODE_APPEND);
            fos.write(linea.getBytes());
            fos.close();

        } catch (Exception e) {
            // Evitar molestar al usuario
        }
    }
}