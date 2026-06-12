package sv.edu.ues.dam135.ev2_crud_servicios.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import sv.edu.ues.dam135.ev2_crud_servicios.R;
import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Servicio;
import sv.edu.ues.dam135.ev2_crud_servicios.data.viewmodel.ServicioViewModel;

public class DialogEliminarServicio extends Dialog {

    private ServicioViewModel viewModel;
    private Servicio servicio;

    public DialogEliminarServicio(@NonNull Context context,
                                  ServicioViewModel viewModel,
                                  Servicio servicio) {
        super(context, R.style.DialogFullWidth);
        this.viewModel = viewModel;
        this.servicio = servicio;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_eliminar_servicio);

        TextView txtMensaje = findViewById(R.id.txtMensajeEliminar);
        Button btnCancelar = findViewById(R.id.btnCancelarEliminar);
        Button btnEliminar = findViewById(R.id.btnConfirmarEliminar);

        // Mensaje personalizado
        txtMensaje.setText("¿Eliminar el servicio \"" + servicio.descripcion + "\"?");

        btnCancelar.setOnClickListener(v -> dismiss());

        btnEliminar.setOnClickListener(v -> {

            // Regla de negocio: no eliminar si está “En proceso”
            if (servicio.estado.equals("En proceso")) {
                Toast.makeText(getContext(),
                        "No se puede eliminar un servicio que está en proceso",
                        Toast.LENGTH_LONG).show();
                dismiss();
                return;
            }

            viewModel.eliminar(servicio);

            Toast.makeText(getContext(), "Servicio eliminado", Toast.LENGTH_SHORT).show();
            dismiss();
        });

        // Forzar ancho completo
        getWindow().setLayout(
                android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                android.view.ViewGroup.LayoutParams.WRAP_CONTENT
        );
    }
}
