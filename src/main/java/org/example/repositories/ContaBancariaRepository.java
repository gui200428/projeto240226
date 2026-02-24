package org.example.repositories;

import org.example.models.ContaBancaria;

import java.util.ArrayList;
import java.util.List;

public class ContaBancariaRepository {
    public ContaBancaria save(ContaBancaria ContaBancaria){
        return new ContaBancaria();
    }

    public List<ContaBancaria> findAll(){
        return new ArrayList<>();
    }

}
