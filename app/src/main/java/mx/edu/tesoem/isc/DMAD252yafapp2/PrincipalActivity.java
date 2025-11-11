package mx.edu.tesoem.isc.DMAD252yafapp2;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import java.util.List;

import DAO.ConexionDAO;
import DTO.DatosDTO;

public class PrincipalActivity extends AppCompatActivity {

    private LinearLayout _dynamic;
    private EditText etNombre, etEdad, etCorreo, etTelefono;
    private Button btnNuevo, btnEditar, btnEliminar;

    private ConexionDAO conexionDAO;
    private DatosDTO registroSeleccionado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_principal);

        inicializarVistas();
        configurarEventos();
        cargarDatosEnCardView();

        deshabilitarCampos();
    }

    private void inicializarVistas() {
        _dynamic = findViewById(R.id._dynamic);
        etNombre = findViewById(R.id.etNombre);
        etEdad = findViewById(R.id.etEdad);
        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        btnNuevo = findViewById(R.id.btnNuevo);
        btnEditar = findViewById(R.id.btnEditar);
        btnEliminar = findViewById(R.id.btnEliminar);

        conexionDAO = new ConexionDAO(this);
    }

    private void configurarEventos() {
        btnNuevo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                irARegistro();
            }
        });

        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (registroSeleccionado != null) {
                    irAActualizacion();
                } else {
                    Toast.makeText(PrincipalActivity.this, "Seleccione un registro para editar", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (registroSeleccionado != null) {
                    mostrarDialogoConfirmacion();
                } else {
                    Toast.makeText(PrincipalActivity.this, "Seleccione un registro para eliminar", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void cargarDatosEnCardView() {
        conexionDAO.open();
        List<DatosDTO> listaDatos = conexionDAO.leerTodos();
        conexionDAO.close();

        _dynamic.removeAllViews();

        for (final DatosDTO datos : listaDatos) {
            // Crear CardView dinámicamente
            CardView cardView = new CardView(this);

            // Configurar el CardView
            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            cardParams.setMargins(4, 4, 4, 8);
            cardView.setLayoutParams(cardParams);
            cardView.setCardElevation(4f);
            cardView.setRadius(6f);
            cardView.setUseCompatPadding(true);
            cardView.setContentPadding(12, 8, 12, 8);
            cardView.setCardBackgroundColor(Color.WHITE);

            // Crear LinearLayout interno
            LinearLayout cardLayout = new LinearLayout(this);
            cardLayout.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            ));
            cardLayout.setOrientation(LinearLayout.VERTICAL);

            // TextView para ID
            TextView tvId = new TextView(this);
            tvId.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            ));
            tvId.setText("ID: " + datos.getId());
            tvId.setTextSize(14);
            tvId.setTextColor(Color.BLUE);
            tvId.setTypeface(tvId.getTypeface(), android.graphics.Typeface.BOLD);

            // TextView para Nombre
            TextView tvNombre = new TextView(this);
            tvNombre.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            ));
            tvNombre.setText("Nombre: " + datos.getNombre());
            tvNombre.setTextSize(12);
            tvNombre.setTextColor(Color.BLACK);
            tvNombre.setPadding(0, 2, 0, 0);

            // TextView para Edad
            TextView tvEdad = new TextView(this);
            tvEdad.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            ));
            tvEdad.setText("Edad: " + datos.getEdad());
            tvEdad.setTextSize(12);
            tvEdad.setTextColor(Color.BLACK);
            tvEdad.setPadding(0, 1, 0, 0);

            // TextView para Correo
            TextView tvCorreo = new TextView(this);
            tvCorreo.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            ));
            tvCorreo.setText("Correo: " + datos.getCorreo());
            tvCorreo.setTextSize(12);
            tvCorreo.setTextColor(Color.BLACK);
            tvCorreo.setPadding(0, 1, 0, 0);

            // TextView para Teléfono
            TextView tvTelefono = new TextView(this);
            tvTelefono.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            ));
            tvTelefono.setText("Teléfono: " + datos.getTelefono());
            tvTelefono.setTextSize(12);
            tvTelefono.setTextColor(Color.BLACK);
            tvTelefono.setPadding(0, 1, 0, 0);

            // Agregar TextViews al layout del CardView
            cardLayout.addView(tvId);
            cardLayout.addView(tvNombre);
            cardLayout.addView(tvEdad);
            cardLayout.addView(tvCorreo);
            cardLayout.addView(tvTelefono);

            // Agregar layout al CardView
            cardView.addView(cardLayout);

            // Configurar click listener
            cardView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    registroSeleccionado = datos;
                    mostrarDatosSeleccionados(datos);
                    habilitarCamposSoloLectura();
                    Toast.makeText(PrincipalActivity.this,
                            "Seleccionado: " + datos.getNombre() + " (ID: " + datos.getId() + ")",
                            Toast.LENGTH_SHORT).show();
                }
            });

            // Agregar CardView al LinearLayout principal
            _dynamic.addView(cardView);
        }

        // Si no hay datos, mostrar mensaje
        if (listaDatos.isEmpty()) {
            TextView tvEmpty = new TextView(this);
            tvEmpty.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            ));
            tvEmpty.setText("No hay contactos registrados");
            tvEmpty.setTextSize(14);
            tvEmpty.setTextColor(Color.GRAY);
            tvEmpty.setGravity(android.view.Gravity.CENTER);
            tvEmpty.setPadding(0, 20, 0, 20);
            _dynamic.addView(tvEmpty);
        }
    }

    private void mostrarDatosSeleccionados(DatosDTO datos) {
        etNombre.setText(datos.getNombre());
        etEdad.setText(datos.getEdad());
        etCorreo.setText(datos.getCorreo());
        etTelefono.setText(datos.getTelefono());
    }

    private void deshabilitarCampos() {
        etNombre.setEnabled(false);
        etEdad.setEnabled(false);
        etCorreo.setEnabled(false);
        etTelefono.setEnabled(false);
        etNombre.setText("Aquí nombre");
        etEdad.setText("Aquí edad");
        etCorreo.setText("Aquí correo");
        etTelefono.setText("Aquí teléfono");

        // Poner texto en negro
        etNombre.setTextColor(Color.BLACK);
        etEdad.setTextColor(Color.BLACK);
        etCorreo.setTextColor(Color.BLACK);
        etTelefono.setTextColor(Color.BLACK);
    }

    private void habilitarCamposSoloLectura() {
        etNombre.setEnabled(true);
        etEdad.setEnabled(true);
        etCorreo.setEnabled(true);
        etTelefono.setEnabled(true);

        etNombre.setFocusable(false);
        etNombre.setClickable(false);
        etEdad.setFocusable(false);
        etEdad.setClickable(false);
        etCorreo.setFocusable(false);
        etCorreo.setClickable(false);
        etTelefono.setFocusable(false);
        etTelefono.setClickable(false);

        // Mantener texto en negro
        etNombre.setTextColor(Color.BLACK);
        etEdad.setTextColor(Color.BLACK);
        etCorreo.setTextColor(Color.BLACK);
        etTelefono.setTextColor(Color.BLACK);
    }

    private void irARegistro() {
        Intent intent = new Intent(this, RegistroActivity.class);
        startActivityForResult(intent, 1);
    }

    private void irAActualizacion() {
        Intent intent = new Intent(this, ActualizacionDatosActivity.class);
        intent.putExtra("ID", registroSeleccionado.getId());
        intent.putExtra("NOMBRE", registroSeleccionado.getNombre());
        intent.putExtra("EDAD", registroSeleccionado.getEdad());
        intent.putExtra("CORREO", registroSeleccionado.getCorreo());
        intent.putExtra("TELEFONO", registroSeleccionado.getTelefono());
        startActivityForResult(intent, 2);
    }

    private void mostrarDialogoConfirmacion() {
        new AlertDialog.Builder(this)
                .setTitle("Confirmar Eliminación")
                .setMessage("¿Estás seguro de que quieres eliminar el registro de " + registroSeleccionado.getNombre() + "?")
                .setPositiveButton("Sí", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        eliminarRegistro();
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }

    private void eliminarRegistro() {
        conexionDAO.open();
        int resultado = conexionDAO.eliminar(registroSeleccionado.getId());
        conexionDAO.close();

        if (resultado > 0) {
            Toast.makeText(this, "Registro ID: " + registroSeleccionado.getId() + " eliminado correctamente", Toast.LENGTH_SHORT).show();
            registroSeleccionado = null;
            deshabilitarCampos();
            cargarDatosEnCardView();
        } else {
            Toast.makeText(this, "Error al eliminar el registro", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            cargarDatosEnCardView();
            registroSeleccionado = null;
            deshabilitarCampos();

            // Mostrar mensajes específicos
            if (requestCode == 1) {
                Toast.makeText(this, "Se ha registrado un nuevo contacto", Toast.LENGTH_SHORT).show();
            } else if (requestCode == 2) {
                Toast.makeText(this, "Se ha actualizado el contacto", Toast.LENGTH_SHORT).show();
            }
        } else if (resultCode == RESULT_CANCELED) {
            if (requestCode == 1) {
                Toast.makeText(this, "Se ha cancelado el registro", Toast.LENGTH_SHORT).show();
            } else if (requestCode == 2) {
                Toast.makeText(this, "Se ha cancelado la actualización", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (conexionDAO != null) {
            conexionDAO.close();
        }
    }
}