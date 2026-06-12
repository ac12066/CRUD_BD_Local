package sv.edu.ues.dam135.ev2_crud_servicios.data.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "clientes")
public class Cliente {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String nombreCompleto;
    public String telefono;
    public String email;
    public String direccion;
    public String municipio;
    public String notas;

    public Cliente(String nombreCompleto, String telefono, String email,
                   String direccion, String municipio, String notas) {
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
        this.municipio = municipio;
        this.notas = notas;
    }
}
