package com.example.av2.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.av2.model.Raca;
import com.example.av2.model.Tipo;
import com.example.av2.repository.PetRepository;

import java.util.List;

public class RacaViewModel extends ViewModel {

    private PetRepository repository;

    public RacaViewModel() {
        repository = new PetRepository();
    }

    public LiveData<List<Tipo>> getTipos() {
        return repository.getTipos();
    }

    public LiveData<List<Raca>> getRacas(Integer idTipo) {
        return repository.getRacas(idTipo);
    }

    public LiveData<Raca> getRaca(Integer id) {
        return repository.getRaca(id);
    }

    public LiveData<Raca> insertRaca(Raca raca) {
        return repository.insertRaca(raca);
    }

    public LiveData<Raca> updateRaca(Integer id, Raca raca) {
        return repository.updateRaca(id, raca);
    }

    public LiveData<Boolean> deleteRaca(Integer id) {
        return repository.deleteRaca(id);
    }
}
