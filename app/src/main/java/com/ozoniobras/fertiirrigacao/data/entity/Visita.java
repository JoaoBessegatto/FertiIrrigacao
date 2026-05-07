package com.ozoniobras.fertiirrigacao.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Visita {

    @PrimaryKey(autoGenerate = true)
    public int id;
    public String cliente;
    public String propriedade;
    public String responsavel;
    public String data;
    public String hora;
    public double volume;
    public double vazao;
    public String tempo;

    public double phSaida;
    public double tempSaida;
    public int ozonioSaida;

    public double phCaixa;
    public double tempCaixa;
    public int ozonioCaixa;

    public double phBarra;
    public double tempBarra;
    public int ozonioBarra;


    public String observacoes;
}