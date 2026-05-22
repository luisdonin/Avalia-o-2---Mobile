package com.example.av2.network;

import com.example.av2.model.Animal;
import com.example.av2.model.Cidade;
import com.example.av2.model.Raca;
import com.example.av2.model.Tipo;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface PetApiService {

    @GET("cidade")
    Call<List<Cidade>> getCidades();

    @GET("cidade/{id}")
    Call<Cidade> getCidade(@Path("id") Integer id);

    @POST("cidade")
    Call<Cidade> insertCidade(@Body Cidade cidade);

    @PUT("cidade/{id}")
    Call<Cidade> updateCidade(@Path("id") Integer id, @Body Cidade cidade);

    @DELETE("cidade/{id}")
    Call<Void> deleteCidade(@Path("id") Integer id);

    @GET("tipo")
    Call<List<Tipo>> getTipos();

    @GET("tipo/{id}")
    Call<Tipo> getTipo(@Path("id") Integer id);

    @POST("tipo")
    Call<Tipo> insertTipo(@Body Tipo tipo);

    @PUT("tipo/{id}")
    Call<Tipo> updateTipo(@Path("id") Integer id, @Body Tipo tipo);

    @DELETE("tipo/{id}")
    Call<Void> deleteTipo(@Path("id") Integer id);

    @GET("raca")
    Call<List<Raca>> getRacas(@Query("tipo") Integer idTipo);

    @GET("raca/{id}")
    Call<Raca> getRaca(@Path("id") Integer id);

    @POST("raca")
    Call<Raca> insertRaca(@Body Raca raca);

    @PUT("raca/{id}")
    Call<Raca> updateRaca(@Path("id") Integer id, @Body Raca raca);

    @DELETE("raca/{id}")
    Call<Void> deleteRaca(@Path("id") Integer id);

    @GET("animal")
    Call<List<Animal>> buscarAnimais(
        @Query("idadeDe") Integer idadeDe,
        @Query("idadeAte") Integer idadeAte,
        @Query("idTipo") Integer idTipo,
        @Query("ddd") Integer ddd,
        @Query("finalidade") String finalidade,
        @Query("idCidade") Integer idCidade,
        @Query("idRaca") Integer idRaca
    );

    @GET("animal/{id}")
    Call<Animal> getAnimal(@Path("id") Integer id);

    @POST("animal")
    Call<Animal> insertAnimal(@Body Animal animal);

    @PUT("animal/{id}")
    Call<Animal> updateAnimal(@Path("id") Integer id, @Body Animal animal);

    @DELETE("animal/{id}")
    Call<Void> deleteAnimal(@Path("id") Integer id);
}
