package mx.edu.tesoem.isc.DMAD252yafapp2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import DAO.ConexionDAO;
import DTO.DatosDTO;

public class RegistroActivity extends AppCompatActivity {

    private EditText etNombre, etEdad, etCorreo, etTelefono;
    private Button btnGrabar, btnCancelar;
    private ConexionDAO conexionDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        inicializarVistas();
        configurarEventos();
    }

    private void inicializarVistas() {
        etNombre = findViewById(R.id.etNombre);
        etEdad = findViewById(R.id.etEdad);
        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        btnGrabar = findViewById(R.id.btnGrabar);
        btnCancelar = findViewById(R.id.btnCancelar);

        conexionDAO = new ConexionDAO(this);
    }

    private void configurarEventos() {
        btnGrabar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarRegistro();
            }
        });

        btnCancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cancelar();
            }
        });
    }

    private void guardarRegistro() {
        String nombre = etNombre.getText().toString().trim();
        String edad = etEdad.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();

        if (nombre.isEmpty() || edad.isEmpty() || correo.isEmpty() || telefono.isEmpty()) {
            Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        DatosDTO nuevoRegistro = new DatosDTO(nombre, edad, correo, telefono);

        conexionDAO.open();
        long resultado = conexionDAO.insertar(nuevoRegistro);
        conexionDAO.close();

        if (resultado != -1) {
            Toast.makeText(this, "Registro guardado correctamente", Toast.LENGTH_SHORT).show();
            setResult(RESULT_OK);
            finish();
        } else {
            Toast.makeText(this, "Error al guardar el registro", Toast.LENGTH_SHORT).show();
        }
    }

    private void cancelar() {
        setResult(RESULT_CANCELED);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (conexionDAO != null) {
            conexionDAO.close();
        }
    }
}