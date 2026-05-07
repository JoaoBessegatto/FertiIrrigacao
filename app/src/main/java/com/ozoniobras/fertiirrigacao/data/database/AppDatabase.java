package com.ozoniobras.fertiirrigacao.data.database;
import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.ozoniobras.fertiirrigacao.data.dao.VisitaDao;
import com.ozoniobras.fertiirrigacao.data.entity.Visita;

@Database(entities = {Visita.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {

    public abstract VisitaDao visitaDao();

    private static AppDatabase INSTANCE;

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "banco_visitas"
                    )
                    .allowMainThreadQueries()
                    .build();
        }
        return INSTANCE;
    }
}