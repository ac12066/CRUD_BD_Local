package sv.edu.ues.dam135.ev2_crud_servicios.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Cliente;

@Dao
public interface ClienteDao {

    @Insert
    void insertar(Cliente cliente);

    @Update
    void actualizar(Cliente cliente);

    @Delete
    void eliminar(Cliente cliente);

    @Query("SELECT * FROM clientes ORDER BY nombreCompleto ASC")
    LiveData<List<Cliente>> obtenerTodos();

    @Query("SELECT * FROM clientes WHERE nombreCompleto LIKE '%' || :nombre || '%' ORDER BY nombreCompleto ASC")
    LiveData<List<Cliente>> buscarPorNombre(String nombre);

    @Query("SELECT COUNT(*) FROM clientes")
    LiveData<Integer> contarClientes();
}
