package sv.edu.ues.dam135.ev2_crud_servicios.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import sv.edu.ues.dam135.ev2_crud_servicios.data.dao.ClienteDao;
import sv.edu.ues.dam135.ev2_crud_servicios.data.database.AppDatabase;
import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Cliente;

public class ClienteRepository {

    private final ClienteDao clienteDao;
    private final ExecutorService executorService;

    public ClienteRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        clienteDao = db.clienteDao();
        executorService = Executors.newSingleThreadExecutor();
    }

    public LiveData<List<Cliente>> obtenerTodos() {
        return clienteDao.obtenerTodos();
    }

    public LiveData<List<Cliente>> buscarPorNombre(String nombre) {
        return clienteDao.buscarPorNombre(nombre);
    }

    public void insertar(Cliente cliente) {
        executorService.execute(() -> clienteDao.insertar(cliente));
    }

    public void actualizar(Cliente cliente) {
        executorService.execute(() -> clienteDao.actualizar(cliente));
    }

    public void eliminar(Cliente cliente) {
        executorService.execute(() -> clienteDao.eliminar(cliente));
    }

    public LiveData<Integer> contarClientes() {
        return clienteDao.contarClientes();
    }
}
