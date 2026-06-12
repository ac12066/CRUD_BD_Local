package sv.edu.ues.dam135.ev2_crud_servicios.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;

import sv.edu.ues.dam135.ev2_crud_servicios.R;
import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Cliente;
import sv.edu.ues.dam135.ev2_crud_servicios.data.viewmodel.ClienteViewModel;

public class DialogNuevoCliente extends Dialog {

    private ClienteViewModel viewModel;

    public DialogNuevoCliente(@NonNull Context context, ClienteViewModel viewModel) {
        super(context, R.style.DialogFullWidth);
        this.viewModel = viewModel;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_nuevo_cliente);

        EditText edtNombre = findViewById(R.id.edtNombre);
        EditText edtTelefono = findViewById(R.id.edtTelefono);
        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtDireccion = findViewById(R.id.edtDireccion);
        EditText edtMunicipio = findViewById(R.id.edtMunicipio);
        EditText edtNotas = findViewById(R.id.edtNotas);

        Button btnCancelar = findViewById(R.id.btnCancelar);
        Button btnGuardar = findViewById(R.id.btnGuardar);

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

            Cliente cliente = new Cliente(
                    nombre,
                    telefono,
                    email,
                    direccion,
                    municipio,
                    notas
            );

            viewModel.insertar(cliente);
            Toast.makeText(getContext(), "Cliente registrado", Toast.LENGTH_SHORT).show();
            dismiss();
        });

        getWindow().setLayout(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
    }
}
