package sv.edu.ues.dam135.ev2_crud_servicios.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;

import sv.edu.ues.dam135.ev2_crud_servicios.R;
import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Cliente;

public class DialogEliminarCliente extends Dialog {

    public interface OnConfirmListener {
        void onConfirm();
    }

    private final Cliente cliente;
    private final OnConfirmListener listener;

    public DialogEliminarCliente(@NonNull Context context,
                                 Cliente cliente,
                                 OnConfirmListener listener) {
        super(context, R.style.DialogFullWidth);
        this.cliente = cliente;
        this.listener = listener;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_eliminar_cliente);

        TextView txtMensaje = findViewById(R.id.txtMensajeEliminarCliente);
        Button btnCancelar = findViewById(R.id.btnCancelarEliminarCliente);
        Button btnEliminar = findViewById(R.id.btnConfirmarEliminarCliente);

        txtMensaje.setText("¿Eliminar al cliente \"" + cliente.nombreCompleto + "\"?");

        btnCancelar.setOnClickListener(v -> dismiss());

        btnEliminar.setOnClickListener(v -> {
            listener.onConfirm();
            dismiss();
        });

        getWindow().setLayout(
                android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                android.view.ViewGroup.LayoutParams.WRAP_CONTENT
        );
    }
}
