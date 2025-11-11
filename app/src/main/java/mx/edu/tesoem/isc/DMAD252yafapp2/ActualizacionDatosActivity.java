package mx.edu.tesoem.isc.DMAD252yafapp2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import DAO.ConexionDAO;
import DTO.DatosDTO;

public class ActualizacionDatosActivity extends AppCompatActivity {

    private EditText etNombre, etEdad, etCorreo, etTelefono;
    private Button btnActualizar, btnCancelar;
    private ConexionDAO conexionDAO;
    private int idRegistro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actualizacion_datos);

        inicializarVistas();
        cargarDatosIntent();
        configurarEventos();
    }

    private void inicializarVistas() {
        etNombre = findViewById(R.id.etNombre);
        etEdad = findViewById(R.id.etEdad);
        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        btnActualizar = findViewById(R.id.btnActualizar);
        btnCancelar = findViewById(R.id.btnCancelar);

        conexionDAO = new ConexionDAO(this);
    }

    private void cargarDatosIntent() {
        Intent intent = getIntent();
        idRegistro = intent.getIntExtra("ID", -1);
        String nombre = intent.getStringExtra("NOMBRE");
        String edad = intent.getStringExtra("EDAD");
        String correo = intent.getStringExtra("CORREO");
        String telefono = intent.getStringExtra("TELEFONO");

        if (idRegistro != -1) {
            etNombre.setText(nombre);
            etEdad.setText(edad);
            etCorreo.setText(correo);
            etTelefono.setText(telefono);
        }
    }

    private void configurarEventos() {
        btnActualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                actualizarRegistro();
            }
        });

        btnCancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cancelar();
            }
        });
    }

    private void actualizarRegistro() {
        String nombre = etNombre.getText().toString().trim();
        String edad = etEdad.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();

        if (nombre.isEmpty() || edad.isEmpty() || correo.isEmpty() || telefono.isEmpty()) {
            Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        DatosDTO datosActualizados = new DatosDTO(idRegistro, nombre, edad, correo, telefono);

        conexionDAO.open();
        int resultado = conexionDAO.actualizar(datosActualizados);
        conexionDAO.close();

        if (resultado > 0) {
            Toast.makeText(this, "Registro actualizado correctamente", Toast.LENGTH_SHORT).show();
            setResult(RESULT_OK);
            finish();
        } else {
            Toast.makeText(this, "Error al actualizar el registro", Toast.LENGTH_SHORT).show();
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