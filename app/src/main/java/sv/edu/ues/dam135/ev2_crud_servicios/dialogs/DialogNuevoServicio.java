package sv.edu.ues.dam135.ev2_crud_servicios.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.List;

import sv.edu.ues.dam135.ev2_crud_servicios.R;
import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Cliente;
import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Servicio;
import sv.edu.ues.dam135.ev2_crud_servicios.data.viewmodel.ClienteViewModel;
import sv.edu.ues.dam135.ev2_crud_servicios.data.viewmodel.ServicioViewModel;

public class DialogNuevoServicio extends Dialog {

    private ServicioViewModel servicioViewModel;
    private ClienteViewModel clienteViewModel;

    private List<Cliente> listaClientes = new ArrayList<>();

    public DialogNuevoServicio(@NonNull Context context,
                               ServicioViewModel servicioViewModel,
                               ClienteViewModel clienteViewModel) {
        super(context, R.style.DialogFullWidth);
        this.servicioViewModel = servicioViewModel;
        this.clienteViewModel = clienteViewModel;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_nuevo_servicio);

        Spinner spCliente = findViewById(R.id.spCliente);
        Spinner spTipo = findViewById(R.id.spTipo);
        Spinner spEstado = findViewById(R.id.spEstado);

        EditText edtDescripcion = findViewById(R.id.edtDescripcion);
        EditText edtManoObra = findViewById(R.id.edtManoObra);
        EditText edtMateriales = findViewById(R.id.edtMateriales);

        Button btnCancelar = findViewById(R.id.btnCancelarServicio);
        Button btnGuardar = findViewById(R.id.btnGuardarServicio);

        // Cargar clientes en spinner
        clienteViewModel.obtenerClientes().observeForever(clientes -> {
            listaClientes = clientes;

            List<String> nombres = new ArrayList<>();
            for (Cliente c : clientes) nombres.add(c.nombreCompleto);

            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    getContext(),
                    android.R.layout.simple_spinner_dropdown_item,
                    nombres
            );
            spCliente.setAdapter(adapter);
        });

        // Tipos de servicio
        String[] tipos = {"Mantenimiento", "Reparación", "Instalación", "Diagnóstico"};
        spTipo.setAdapter(new ArrayAdapter<>(getContext(),
                android.R.layout.simple_spinner_dropdown_item, tipos));

        // Estados
        String[] estados = {"Pendiente", "En proceso", "Completado"};
        spEstado.setAdapter(new ArrayAdapter<>(getContext(),
                android.R.layout.simple_spinner_dropdown_item, estados));

        btnCancelar.setOnClickListener(v -> dismiss());

        btnGuardar.setOnClickListener(v -> {

            if (listaClientes.isEmpty()) {
                Toast.makeText(getContext(), "Debe registrar clientes primero", Toast.LENGTH_SHORT).show();
                return;
            }

            int clienteIndex = spCliente.getSelectedItemPosition();
            Cliente cliente = listaClientes.get(clienteIndex);

            String tipo = spTipo.getSelectedItem().toString();
            String estado = spEstado.getSelectedItem().toString();
            String descripcion = edtDescripcion.getText().toString().trim();

            double manoObra = edtManoObra.getText().toString().isEmpty() ? 0 :
                    Double.parseDouble(edtManoObra.getText().toString());

            double materiales = edtMateriales.getText().toString().isEmpty() ? 0 :
                    Double.parseDouble(edtMateriales.getText().toString());

            if (descripcion.isEmpty()) {
                Toast.makeText(getContext(), "La descripción es obligatoria", Toast.LENGTH_SHORT).show();
                return;
            }

            Servicio servicio = new Servicio(
                    cliente.id,
                    tipo,
                    estado,
                    descripcion,
                    manoObra,
                    materiales,
                    System.currentTimeMillis()
            );

            servicioViewModel.insertar(servicio);

            Toast.makeText(getContext(), "Servicio registrado", Toast.LENGTH_SHORT).show();
            dismiss();
        });

        // Forzar ancho completo
        getWindow().setLayout(
                android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                android.view.ViewGroup.LayoutParams.WRAP_CONTENT
        );
    }
}
