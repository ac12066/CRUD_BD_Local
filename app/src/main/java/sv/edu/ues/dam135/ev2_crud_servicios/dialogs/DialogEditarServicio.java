package sv.edu.ues.dam135.ev2_crud_servicios.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.List;

import sv.edu.ues.dam135.ev2_crud_servicios.R;
import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Cliente;
import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Servicio;
import sv.edu.ues.dam135.ev2_crud_servicios.data.viewmodel.ClienteViewModel;
import sv.edu.ues.dam135.ev2_crud_servicios.data.viewmodel.ServicioViewModel;

public class DialogEditarServicio extends Dialog {

    private ServicioViewModel servicioViewModel;
    private ClienteViewModel clienteViewModel;
    private Servicio servicio;

    private List<Cliente> listaClientes = new ArrayList<>();

    public DialogEditarServicio(@NonNull Context context,
                                ServicioViewModel servicioViewModel,
                                ClienteViewModel clienteViewModel,
                                Servicio servicio) {
        super(context, R.style.DialogFullWidth);
        this.servicioViewModel = servicioViewModel;
        this.clienteViewModel = clienteViewModel;
        this.servicio = servicio;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_nuevo_servicio);

        TextView titulo = findViewById(R.id.txtTituloServicio);
        Spinner spCliente = findViewById(R.id.spCliente);
        Spinner spTipo = findViewById(R.id.spTipo);
        Spinner spEstado = findViewById(R.id.spEstado);

        EditText edtDescripcion = findViewById(R.id.edtDescripcion);
        EditText edtManoObra = findViewById(R.id.edtManoObra);
        EditText edtMateriales = findViewById(R.id.edtMateriales);

        Button btnCancelar = findViewById(R.id.btnCancelarServicio);
        Button btnGuardar = findViewById(R.id.btnGuardarServicio);

        // Cambiar título y botón
        titulo.setText("Editar Servicio");
        btnGuardar.setText("Actualizar");

        // Precargar campos
        edtDescripcion.setText(servicio.descripcion);
        edtManoObra.setText(String.valueOf(servicio.manoObra));
        edtMateriales.setText(String.valueOf(servicio.materiales));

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

            // Seleccionar el cliente actual
            for (int i = 0; i < clientes.size(); i++) {
                if (clientes.get(i).id == servicio.clienteId) {
                    spCliente.setSelection(i);
                    break;
                }
            }
        });

        // Tipos
        String[] tipos = {"Mantenimiento", "Reparación", "Instalación", "Diagnóstico"};
        ArrayAdapter<String> adapterTipos = new ArrayAdapter<>(getContext(),
                android.R.layout.simple_spinner_dropdown_item, tipos);
        spTipo.setAdapter(adapterTipos);

        // Seleccionar tipo actual
        for (int i = 0; i < tipos.length; i++) {
            if (tipos[i].equals(servicio.tipoServicio)) {
                spTipo.setSelection(i);
                break;
            }
        }

        // Estados
        String[] estados = {"Pendiente", "En proceso", "Completado"};
        ArrayAdapter<String> adapterEstados = new ArrayAdapter<>(getContext(),
                android.R.layout.simple_spinner_dropdown_item, estados);
        spEstado.setAdapter(adapterEstados);

        // Seleccionar estado actual
        for (int i = 0; i < estados.length; i++) {
            if (estados[i].equals(servicio.estado)) {
                spEstado.setSelection(i);
                break;
            }
        }

        btnCancelar.setOnClickListener(v -> dismiss());

        btnGuardar.setOnClickListener(v -> {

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

            // Actualizar objeto
            servicio.clienteId = cliente.id;
            servicio.tipoServicio = tipo;
            servicio.estado = estado;
            servicio.descripcion = descripcion;
            servicio.manoObra = manoObra;
            servicio.materiales = materiales;

            servicioViewModel.actualizar(servicio);

            Toast.makeText(getContext(), "Servicio actualizado", Toast.LENGTH_SHORT).show();
            dismiss();
        });

        // Forzar ancho completo
        getWindow().setLayout(
                android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                android.view.ViewGroup.LayoutParams.WRAP_CONTENT
        );
    }
}
