package com.example.av2.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.example.av2.model.Tipo;
import com.example.av2.repository.PetRepository;
import java.util.List;

public class TipoViewModel extends ViewModel {

    private PetRepository repository;

    public TipoViewModel() {
        repository = new PetRepository();
    }

    public LiveData<List<Tipo>> getTipos() {
        return repository.getTipos();
    }

    public LiveData<Tipo> insertTipo(Tipo tipo) {
        return repository.insertTipo(tipo);
    }

    public LiveData<Tipo> updateTipo(Integer id, Tipo tipo) {
        return repository.updateTipo(id, tipo);
    }

    public LiveData<Boolean> deleteTipo(Integer id) {
        return repository.deleteTipo(id);
    }
}
