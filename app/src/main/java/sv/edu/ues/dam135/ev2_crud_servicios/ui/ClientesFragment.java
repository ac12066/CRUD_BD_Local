package sv.edu.ues.dam135.ev2_crud_servicios.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import sv.edu.ues.dam135.ev2_crud_servicios.R;
import sv.edu.ues.dam135.ev2_crud_servicios.adapters.ClienteAdapter;
import sv.edu.ues.dam135.ev2_crud_servicios.data.viewmodel.ClienteViewModel;
import sv.edu.ues.dam135.ev2_crud_servicios.data.viewmodel.ServicioViewModel;
import sv.edu.ues.dam135.ev2_crud_servicios.dialogs.DialogEditarCliente;
import sv.edu.ues.dam135.ev2_crud_servicios.dialogs.DialogEliminarCliente;
import sv.edu.ues.dam135.ev2_crud_servicios.dialogs.DialogNuevoCliente;

public class ClientesFragment extends Fragment {

    private ClienteViewModel clienteViewModel;
    private ServicioViewModel servicioViewModel;
    private ClienteAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_clientes, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        EditText edtBuscar = view.findViewById(R.id.edtBuscarCliente);
        RecyclerView rvClientes = view.findViewById(R.id.rvClientes);
        FloatingActionButton fabAgregar = view.findViewById(R.id.fabAgregarCliente);

        adapter = new ClienteAdapter();
        rvClientes.setLayoutManager(new LinearLayoutManager(getContext()));
        rvClientes.setAdapter(adapter);

        adapter.setOnItemClickListener(cliente -> {
            DialogEditarCliente dialog = new DialogEditarCliente(getContext(), clienteViewModel, cliente);
            dialog.show();
        });

        adapter.setOnItemLongClickListener(cliente -> {

            DialogEliminarCliente dialog = new DialogEliminarCliente(
                    getContext(),
                    cliente,
                    () -> {

                        servicioViewModel.contarServiciosDeCliente(cliente.id)
                                .observe(getViewLifecycleOwner(), cantidad -> {

                                    if (cantidad != null && cantidad > 0) {
                                        Toast.makeText(getContext(),
                                                "No se puede eliminar un cliente con servicios registrados",
                                                Toast.LENGTH_LONG).show();
                                        return;
                                    }

                                    clienteViewModel.eliminar(cliente);
                                    Toast.makeText(getContext(), "Cliente eliminado", Toast.LENGTH_SHORT).show();
                                });
                    }
            );

            dialog.show();
        });


        clienteViewModel = new ViewModelProvider(this).get(ClienteViewModel.class);
        servicioViewModel = new ViewModelProvider(this).get(ServicioViewModel.class);

        TextView txtNoClientes = view.findViewById(R.id.txtNoClientes);

        clienteViewModel.obtenerClientes().observe(getViewLifecycleOwner(), clientes -> {

            if (clientes == null || clientes.isEmpty()) {
                txtNoClientes.setVisibility(View.VISIBLE);
            } else {
                txtNoClientes.setVisibility(View.GONE);
            }

            adapter.setLista(clientes);
        });

        edtBuscar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                clienteViewModel.buscarPorNombre(s.toString())
                        .observe(getViewLifecycleOwner(), clientes ->
                                adapter.setLista(clientes)
                        );
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        fabAgregar.setOnClickListener(v -> {
            DialogNuevoCliente dialog = new DialogNuevoCliente(getContext(), clienteViewModel);
            dialog.show();
        });
    }
}
