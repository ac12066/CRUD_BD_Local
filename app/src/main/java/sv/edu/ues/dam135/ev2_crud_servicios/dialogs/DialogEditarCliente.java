package sv.edu.ues.dam135.ev2_crud_servicios.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import sv.edu.ues.dam135.ev2_crud_servicios.R;
import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Cliente;
import sv.edu.ues.dam135.ev2_crud_servicios.data.viewmodel.ClienteViewModel;

public class DialogEditarCliente extends Dialog {

    private ClienteViewModel viewModel;
    private Cliente cliente;

    public DialogEditarCliente(@NonNull Context context, ClienteViewModel viewModel, Cliente cliente) {
        super(context, R.style.DialogFullWidth);
        this.viewModel = viewModel;
        this.cliente = cliente;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_nuevo_cliente);

        // Referencias
        TextView titulo = findViewById(R.id.textViewTitulo);
        EditText edtNombre = findViewById(R.id.edtNombre);
        EditText edtTelefono = findViewById(R.id.edtTelefono);
        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtDireccion = findViewById(R.id.edtDireccion);
        EditText edtMunicipio = findViewById(R.id.edtMunicipio);
        EditText edtNotas = findViewById(R.id.edtNotas);

        Button btnCancelar = findViewById(R.id.btnCancelar);
        Button btnGuardar = findViewById(R.id.btnGuardar);

        // Cambiar título
        titulo.setText("Editar Cliente");

        // Cambiar texto del botón
        btnGuardar.setText("Actualizar");

        // Precargar datos
        edtNombre.setText(cliente.nombreCompleto);
        edtTelefono.setText(cliente.telefono);
        edtEmail.setText(cliente.email);
        edtDireccion.setText(cliente.direccion);
        edtMunicipio.setText(cliente.municipio);
        edtNotas.setText(cliente.notas);

        btnCancelar.setOnClickListener(v -> dismiss());

        btnGuardar.setOnClickListener(v -> {

            String nombre = edtNombre.getText().toString().trim();
            String telefono = edtTelefono.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String direccion = edtDireccion.getText().toString().trim();
            String municipio = edtMunicipio.getText().toString().trim();
            String notas = edtNotas.getText().toString().trim();

            if (nombre.isEmpty()) {
                Toast.makeText(getContext(), "El nombre es obligatorio", Toast.LENGTH_SHORT).show();
                return;
            }

            // Actualizar objeto
            cliente.nombreCompleto = nombre;
            cliente.telefono = telefono;
            cliente.email = email;
            cliente.direccion = direccion;
            cliente.municipio = municipio;
            cliente.notas = notas;

            viewModel.actualizar(cliente);

            Toast.makeText(getContext(), "Cliente actualizado", Toast.LENGTH_SHORT).show();
            dismiss();
        });

        // Forzar ancho completo
        getWindow().setLayout(
                android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                android.view.ViewGroup.LayoutParams.WRAP_CONTENT
        );
    }
}
