package com.example.av2.repository;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.av2.model.Animal;
import com.example.av2.model.Cidade;
import com.example.av2.model.Raca;
import com.example.av2.model.Tipo;
import com.example.av2.network.PetApiService;
import com.example.av2.network.RetrofitClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PetRepository {

    private final PetApiService apiService;

    public PetRepository() {
        apiService = RetrofitClient.getApiService();
    }

    public LiveData<List<Cidade>> getCidades() {
        MutableLiveData<List<Cidade>> data = new MutableLiveData<>();
        apiService.getCidades().enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<Cidade>> call, @NonNull Response<List<Cidade>> response) {
                if (response.isSuccessful()) data.setValue(response.body());
                else data.setValue(null);
            }
            @Override
            public void onFailure(@NonNull Call<List<Cidade>> call, @NonNull Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Cidade> getCidade(Integer id) {
        MutableLiveData<Cidade> data = new MutableLiveData<>();
        apiService.getCidade(id).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Cidade> call, @NonNull Response<Cidade> response) {
                if (response.isSuccessful()) data.setValue(response.body());
                else data.setValue(null);
            }
            @Override
            public void onFailure(@NonNull Call<Cidade> call, @NonNull Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Cidade> insertCidade(Cidade cidade) {
        MutableLiveData<Cidade> data = new MutableLiveData<>();
        apiService.insertCidade(cidade).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Cidade> call, @NonNull Response<Cidade> response) {
                if (response.isSuccessful()) data.setValue(response.body());
                else data.setValue(null);
            }
            @Override
            public void onFailure(@NonNull Call<Cidade> call, @NonNull Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Cidade> updateCidade(Integer id, Cidade cidade) {
        MutableLiveData<Cidade> data = new MutableLiveData<>();
        apiService.updateCidade(id, cidade).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Cidade> call, @NonNull Response<Cidade> response) {
                if (response.isSuccessful()) data.setValue(response.body());
                else data.setValue(null);
            }
            @Override
            public void onFailure(@NonNull Call<Cidade> call, @NonNull Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Boolean> deleteCidade(Integer id) {
        MutableLiveData<Boolean> data = new MutableLiveData<>();
        apiService.deleteCidade(id).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                data.setValue(response.isSuccessful());
            }
            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                data.setValue(false);
            }
        });
        return data;
    }

    public LiveData<List<Tipo>> getTipos() {
        MutableLiveData<List<Tipo>> data = new MutableLiveData<>();
        apiService.getTipos().enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<Tipo>> call, @NonNull Response<List<Tipo>> response) {
                if (response.isSuccessful()) data.setValue(response.body());
                else data.setValue(null);
            }
            @Override
            public void onFailure(@NonNull Call<List<Tipo>> call, @NonNull Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Tipo> getTipo(Integer id) {
        MutableLiveData<Tipo> data = new MutableLiveData<>();
        apiService.getTipo(id).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Tipo> call, @NonNull Response<Tipo> response) {
                if (response.isSuccessful()) data.setValue(response.body());
                else data.setValue(null);
            }
            @Override
            public void onFailure(@NonNull Call<Tipo> call, @NonNull Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Tipo> insertTipo(Tipo tipo) {
        MutableLiveData<Tipo> data = new MutableLiveData<>();
        apiService.insertTipo(tipo).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Tipo> call, @NonNull Response<Tipo> response) {
                if (response.isSuccessful()) data.setValue(response.body());
                else data.setValue(null);
            }
            @Override
            public void onFailure(@NonNull Call<Tipo> call, @NonNull Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Tipo> updateTipo(Integer id, Tipo tipo) {
        MutableLiveData<Tipo> data = new MutableLiveData<>();
        apiService.updateTipo(id, tipo).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Tipo> call, @NonNull Response<Tipo> response) {
                if (response.isSuccessful()) data.setValue(response.body());
                else data.setValue(null);
            }
            @Override
            public void onFailure(@NonNull Call<Tipo> call, @NonNull Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Boolean> deleteTipo(Integer id) {
        MutableLiveData<Boolean> data = new MutableLiveData<>();
        apiService.deleteTipo(id).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                data.setValue(response.isSuccessful());
            }
            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                data.setValue(false);
            }
        });
        return data;
    }

    public LiveData<List<Raca>> getRacas(Integer idTipo) {
        MutableLiveData<List<Raca>> data = new MutableLiveData<>();
        apiService.getRacas(idTipo).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<Raca>> call, @NonNull Response<List<Raca>> response) {
                if (response.isSuccessful()) data.setValue(response.body());
                else data.setValue(null);
            }
            @Override
            public void onFailure(@NonNull Call<List<Raca>> call, @NonNull Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Raca> getRaca(Integer id) {
        MutableLiveData<Raca> data = new MutableLiveData<>();
        apiService.getRaca(id).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Raca> call, @NonNull Response<Raca> response) {
                if (response.isSuccessful()) data.setValue(response.body());
                else data.setValue(null);
            }
            @Override
            public void onFailure(@NonNull Call<Raca> call, @NonNull Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Raca> insertRaca(Raca raca) {
        MutableLiveData<Raca> data = new MutableLiveData<>();
        apiService.insertRaca(raca).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Raca> call, @NonNull Response<Raca> response) {
                if (response.isSuccessful()) data.setValue(response.body());
                else data.setValue(null);
            }
            @Override
            public void onFailure(@NonNull Call<Raca> call, @NonNull Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Raca> updateRaca(Integer id, Raca raca) {
        MutableLiveData<Raca> data = new MutableLiveData<>();
        apiService.updateRaca(id, raca).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Raca> call, @NonNull Response<Raca> response) {
                if (response.isSuccessful()) data.setValue(response.body());
                else data.setValue(null);
            }
            @Override
            public void onFailure(@NonNull Call<Raca> call, @NonNull Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Boolean> deleteRaca(Integer id) {
        MutableLiveData<Boolean> data = new MutableLiveData<>();
        apiService.deleteRaca(id).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                data.setValue(response.isSuccessful());
            }
            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                data.setValue(false);
            }
        });
        return data;
    }

    public LiveData<List<Animal>> buscarAnimais(Integer idadeDe, Integer idadeAte, Integer idTipo, Integer ddd, String finalidade, Integer idCidade, Integer idRaca) {
        MutableLiveData<List<Animal>> data = new MutableLiveData<>();
        apiService.buscarAnimais(idadeDe, idadeAte, idTipo, ddd, finalidade, idCidade, idRaca).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<List<Animal>> call, @NonNull Response<List<Animal>> response) {
                if (response.isSuccessful()) data.setValue(response.body());
                else data.setValue(null);
            }
            @Override
            public void onFailure(@NonNull Call<List<Animal>> call, @NonNull Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Animal> getAnimal(Integer id) {
        MutableLiveData<Animal> data = new MutableLiveData<>();
        apiService.getAnimal(id).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Animal> call, @NonNull Response<Animal> response) {
                if (response.isSuccessful()) data.setValue(response.body());
                else data.setValue(null);
            }
            @Override
            public void onFailure(@NonNull Call<Animal> call, @NonNull Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Animal> insertAnimal(Animal animal) {
        MutableLiveData<Animal> data = new MutableLiveData<>();
        apiService.insertAnimal(animal).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Animal> call, @NonNull Response<Animal> response) {
                if (response.isSuccessful()) data.setValue(response.body());
                else data.setValue(null);
            }
            @Override
            public void onFailure(@NonNull Call<Animal> call, @NonNull Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Animal> updateAnimal(Integer id, Animal animal) {
        MutableLiveData<Animal> data = new MutableLiveData<>();
        apiService.updateAnimal(id, animal).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Animal> call, @NonNull Response<Animal> response) {
                if (response.isSuccessful()) data.setValue(response.body());
                else data.setValue(null);
            }
            @Override
            public void onFailure(@NonNull Call<Animal> call, @NonNull Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Boolean> deleteAnimal(Integer id) {
        MutableLiveData<Boolean> data = new MutableLiveData<>();
        apiService.deleteAnimal(id).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                data.setValue(response.isSuccessful());
            }
            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                data.setValue(false);
            }
        });
        return data;
    }
}
