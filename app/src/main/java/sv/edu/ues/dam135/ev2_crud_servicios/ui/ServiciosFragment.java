package sv.edu.ues.dam135.ev2_crud_servicios.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import sv.edu.ues.dam135.ev2_crud_servicios.R;
import sv.edu.ues.dam135.ev2_crud_servicios.adapters.ServicioAdapter;
import sv.edu.ues.dam135.ev2_crud_servicios.data.viewmodel.ClienteViewModel;
import sv.edu.ues.dam135.ev2_crud_servicios.data.viewmodel.ServicioViewModel;
import sv.edu.ues.dam135.ev2_crud_servicios.dialogs.DialogEditarServicio;
import sv.edu.ues.dam135.ev2_crud_servicios.dialogs.DialogEliminarServicio;
import sv.edu.ues.dam135.ev2_crud_servicios.dialogs.DialogNuevoServicio;

public class ServiciosFragment extends Fragment {

    private ServicioViewModel servicioViewModel;
    private ClienteViewModel clienteViewModel;
    private ServicioAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_servicios, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        RecyclerView rvServicios = view.findViewById(R.id.rvServicios);
        FloatingActionButton fabAgregar = view.findViewById(R.id.fabAgregarServicio);

        servicioViewModel = new ViewModelProvider(this).get(ServicioViewModel.class);
        clienteViewModel = new ViewModelProvider(this).get(ClienteViewModel.class);

        adapter = new ServicioAdapter();
        rvServicios.setLayoutManager(new LinearLayoutManager(getContext()));
        rvServicios.setAdapter(adapter);

        TextView txtNoServicios = view.findViewById(R.id.txtNoServicios);

        servicioViewModel.obtenerTodos().observe(getViewLifecycleOwner(), servicios -> {

            if (servicios == null || servicios.isEmpty()) {
                txtNoServicios.setVisibility(View.VISIBLE);
            } else {
                txtNoServicios.setVisibility(View.GONE);
            }

            adapter.setLista(servicios);
        });


        adapter.setOnItemLongClickListener(servicio -> {
            DialogEliminarServicio dialog = new DialogEliminarServicio(
                    getContext(),
                    servicioViewModel,
                    servicio
            );
            dialog.show();
        });

        adapter.setOnItemClickListener(servicio -> {
            DialogEditarServicio dialog = new DialogEditarServicio(
                    getContext(),
                    servicioViewModel,
                    clienteViewModel,
                    servicio
            );
            dialog.show();
        });

        // Validación: no permitir registrar servicios si no hay clientes
        clienteViewModel.contarClientes().observe(getViewLifecycleOwner(), totalClientes -> {

            fabAgregar.setOnClickListener(btn -> {

                if (totalClientes == null || totalClientes == 0) {
                    Snackbar.make(view, "Debe registrar clientes antes de agregar servicios", Snackbar.LENGTH_LONG).show();
                    return;
                }

                DialogNuevoServicio dialog = new DialogNuevoServicio(
                        getContext(),
                        servicioViewModel,
                        clienteViewModel
                );
                dialog.show();
            });

        });

        // Observación de servicios (por ahora vacía, se llenará cuando agreguemos el diálogo)
        // servicioViewModel.obtenerPorCliente(clienteId).observe(...)
    }
}
