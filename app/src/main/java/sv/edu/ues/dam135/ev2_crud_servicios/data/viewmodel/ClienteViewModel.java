package sv.edu.ues.dam135.ev2_crud_servicios.data.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Cliente;
import sv.edu.ues.dam135.ev2_crud_servicios.data.repository.ClienteRepository;

public class ClienteViewModel extends AndroidViewModel {

    private final ClienteRepository repository;
    private final LiveData<List<Cliente>> listaClientes;

    public ClienteViewModel(@NonNull Application application) {
        super(application);
        repository = new ClienteRepository(application);
        listaClientes = repository.obtenerTodos();
    }

    public LiveData<List<Cliente>> obtenerClientes() {
        return listaClientes;
    }

    public LiveData<List<Cliente>> buscarPorNombre(String nombre) {
        return repository.buscarPorNombre(nombre);
    }

    public void insertar(Cliente cliente) {
        repository.insertar(cliente);
    }

    public void actualizar(Cliente cliente) {
        repository.actualizar(cliente);
    }

    public void eliminar(Cliente cliente) {
        repository.eliminar(cliente);
    }

    public LiveData<Integer> contarClientes() {
        return repository.contarClientes();
    }
}
