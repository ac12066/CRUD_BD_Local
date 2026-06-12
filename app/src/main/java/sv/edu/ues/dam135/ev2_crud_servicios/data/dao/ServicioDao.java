package sv.edu.ues.dam135.ev2_crud_servicios.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Servicio;

@Dao
public interface ServicioDao {

    @Insert
    void insertar(Servicio servicio);

    @Update
    void actualizar(Servicio servicio);

    @Delete
    void eliminar(Servicio servicio);

    @Query("SELECT * FROM servicios WHERE clienteId = :clienteId ORDER BY fechaRegistro DESC")
    LiveData<List<Servicio>> obtenerPorCliente(int clienteId);

    @Query("SELECT * FROM servicios WHERE id = :id LIMIT 1")
    Servicio obtenerPorId(int id);

    @Query("SELECT estado FROM servicios WHERE id = :id LIMIT 1")
    String obtenerEstado(int id);

    @Query("SELECT COUNT(*) FROM servicios WHERE clienteId = :clienteId")
    LiveData<Integer> contarServiciosDeCliente(int clienteId);

    @Query("SELECT * FROM servicios ORDER BY fechaRegistro DESC")
    LiveData<List<Servicio>> obtenerTodos();
}
