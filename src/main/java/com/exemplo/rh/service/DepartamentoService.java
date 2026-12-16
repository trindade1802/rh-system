package com.exemplo.rh.service;

import com.exemplo.rh.model.Departamento;
import com.exemplo.rh.repository.DepartamentoRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.Optional;

@Service
public class DepartamentoService {
    @Autowired
    private DepartamentoRepository repo;

    public Departamento salvar(Departamento d){ return repo.save(d); }
    public List<Departamento> listar(){ return repo.findAll(); }
    public Optional<Departamento> porId(Long id){ return repo.findById(id); }
    public void excluir(Long id){ repo.deleteById(id); }
}
