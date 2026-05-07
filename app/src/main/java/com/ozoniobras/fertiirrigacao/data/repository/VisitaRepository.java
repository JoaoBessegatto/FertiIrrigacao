package com.ozoniobras.fertiirrigacao.data.repository;

import android.content.Context;

import com.ozoniobras.fertiirrigacao.data.database.AppDatabase;
import com.ozoniobras.fertiirrigacao.data.entity.Visita;

import java.util.List;

public class VisitaRepository {

    private final AppDatabase db;

    public VisitaRepository(Context context) {
        db = AppDatabase.getInstance(context);
    }

    public void salvar(Visita visita) {
        db.visitaDao().inserir(visita);
    }

    public List<Visita> listar() {
        return db.visitaDao().listar();
    }

    public List<Visita> listarUltimas() {
        return db.visitaDao().listarUltimas();
    }
}