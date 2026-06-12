package sv.edu.ues.dam135.ev2_crud_servicios.data.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "servicios")
public class Servicio {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public int clienteId; // Relación con Cliente

    public String tipoServicio;
    public String estado;
    public String descripcion;
    public double manoObra;
    public double materiales;
    public long fechaRegistro;

    public Servicio(int clienteId, String tipoServicio, String estado,
                    String descripcion, double manoObra, double materiales,
                    long fechaRegistro) {

        this.clienteId = clienteId;
        this.tipoServicio = tipoServicio;
        this.estado = estado;
        this.descripcion = descripcion;
        this.manoObra = manoObra;
        this.materiales = materiales;
        this.fechaRegistro = fechaRegistro;
    }
}
