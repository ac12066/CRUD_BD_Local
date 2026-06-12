package sv.edu.ues.dam135.ev2_crud_servicios.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import sv.edu.ues.dam135.ev2_crud_servicios.R;
import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Servicio;

public class ServicioAdapter extends RecyclerView.Adapter<ServicioAdapter.ServicioViewHolder> {

    private List<Servicio> lista = new ArrayList<>();
    private OnItemClickListener listener;
    private OnItemLongClickListener longClickListener;

    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.longClickListener = listener;
    }

    public interface OnItemClickListener {
        void onItemClick(Servicio servicio);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Servicio servicio);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setLista(List<Servicio> nuevaLista) {
        this.lista = nuevaLista;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ServicioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_servicio, parent, false);
        return new ServicioViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ServicioViewHolder holder, int position) {
        Servicio servicio = lista.get(position);

        holder.txtTipo.setText(servicio.tipoServicio);
        holder.txtEstado.setText(servicio.estado);

        double total = servicio.manoObra + servicio.materiales;
        holder.txtTotal.setText("$" + total);

        String fecha = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                .format(new Date(servicio.fechaRegistro));
        holder.txtFecha.setText(fecha);
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    class ServicioViewHolder extends RecyclerView.ViewHolder {

        TextView txtTipo, txtEstado, txtTotal, txtFecha;

        public ServicioViewHolder(@NonNull View itemView) {
            super(itemView);

            txtTipo = itemView.findViewById(R.id.txtTipoServicio);
            txtEstado = itemView.findViewById(R.id.txtEstadoServicio);
            txtTotal = itemView.findViewById(R.id.txtTotalServicio);
            txtFecha = itemView.findViewById(R.id.txtFechaServicio);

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
