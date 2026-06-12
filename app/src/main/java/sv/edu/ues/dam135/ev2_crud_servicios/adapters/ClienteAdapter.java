package sv.edu.ues.dam135.ev2_crud_servicios.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import sv.edu.ues.dam135.ev2_crud_servicios.R;
import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Cliente;

public class ClienteAdapter extends RecyclerView.Adapter<ClienteAdapter.ClienteViewHolder> {

    private List<Cliente> lista = new ArrayList<>();
    private OnItemClickListener listener;
    private OnItemLongClickListener longClickListener;

    public interface OnItemClickListener {
        void onItemClick(Cliente cliente);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Cliente cliente);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.longClickListener = listener;
    }

    public void setLista(List<Cliente> nuevaLista) {
        this.lista = nuevaLista;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ClienteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cliente, parent, false);
        return new ClienteViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ClienteViewHolder holder, int position) {
        Cliente cliente = lista.get(position);
        holder.txtNombre.setText(cliente.nombreCompleto);
        holder.txtTelefono.setText(cliente.telefono);
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    class ClienteViewHolder extends RecyclerView.ViewHolder {

        TextView txtNombre, txtTelefono;

        public ClienteViewHolder(@NonNull View itemView) {
            super(itemView);

            txtNombre = itemView.findViewById(R.id.txtNombreCliente);
            txtTelefono = itemView.findViewById(R.id.txtTelefonoCliente);

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onItemClick(lista.get(getAdapterPosition()));
                }
            });

            itemView.setOnLongClickListener(v -> {
                if (longClickListener != null) {
                    longClickListener.onItemLongClick(lista.get(getAdapterPosition()));
                }
                return true;
            });
        }
    }
}
