package com.ozoniobras.fertiirrigacao.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.ozoniobras.fertiirrigacao.data.entity.Visita;

import java.util.List;

@Dao
public interface VisitaDao {

    @Insert
    void inserir(Visita visita);

    @Query("SELECT * FROM Visita ORDER BY id DESC")
    List<Visita> listar();

    @Query("SELECT * FROM Visita ORDER BY id DESC LIMIT 5")
     List<Visita> listarUltimas();

}