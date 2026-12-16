package com.exemplo.rh.service;

import com.exemplo.rh.model.Cargo;
import com.exemplo.rh.repository.CargoRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.Optional;

@Service
public class CargoService {
    @Autowired
    private CargoRepository repo;

    public Cargo salvar(Cargo c){ return repo.save(c); }
    public List<Cargo> listar(){ return repo.findAll(); }
    public Optional<Cargo> porId(Long id){ return repo.findById(id); }
    public void excluir(Long id){ repo.deleteById(id); }
}
