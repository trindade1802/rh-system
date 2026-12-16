package com.exemplo.rh.service;

import com.exemplo.rh.model.Funcionario;
import com.exemplo.rh.repository.FuncionarioRepository;
import com.exemplo.rh.repository.DepartamentoRepository;
import com.exemplo.rh.repository.CargoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import java.time.LocalDate;
import java.util.Optional;

@Service
public class FuncionarioService {
    private final FuncionarioRepository funcionarioRepo;
    private final DepartamentoRepository departamentoRepo;
    private final CargoRepository cargoRepo;

    @Autowired
    public FuncionarioService(FuncionarioRepository fRepo, DepartamentoRepository dRepo, CargoRepository cRepo){
        this.funcionarioRepo = fRepo; this.departamentoRepo = dRepo; this.cargoRepo = cRepo;
    }

    public Funcionario salvar(Funcionario f) {
        if (f.getChefe() != null && f.getChefe().getId()!=null && f.getId()!=null && f.getChefe().getId().equals(f.getId())) {
            throw new IllegalArgumentException("Um funcionário não pode ser chefe de si mesmo.");
        }
        if (f.getDataContratacao() != null && f.getDataContratacao().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Data de contratação não pode ser futura.");
        }
        if (f.getSalario() != null && f.getSalario() <= 0) {
            throw new IllegalArgumentException("Salário deve ser positivo.");
        }

        funcionarioRepo.findByCpf(f.getCpf()).ifPresent(existing -> {
            if (f.getId()==null || !existing.getId().equals(f.getId()))
                throw new IllegalArgumentException("CPF já cadastrado.");
        });
        funcionarioRepo.findByEmail(f.getEmail()).ifPresent(existing -> {
            if (f.getId()==null || !existing.getId().equals(f.getId()))
                throw new IllegalArgumentException("Email já cadastrado.");
        });

        if (f.getDepartamento()!=null && f.getDepartamento().getId()!=null) {
            departamentoRepo.findById(f.getDepartamento().getId())
                .orElseThrow(() -> new IllegalArgumentException("Departamento inválido."));
        }
        if (f.getCargo()!=null && f.getCargo().getId()!=null) {
            cargoRepo.findById(f.getCargo().getId())
                .orElseThrow(() -> new IllegalArgumentException("Cargo inválido."));
        }

        return funcionarioRepo.save(f);
    }

    public void excluir(Long id){
        Funcionario f = funcionarioRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Funcionário não encontrado"));
        boolean temSubordinados = funcionarioRepo.existsByChefeId(f.getId());
        if (temSubordinados) {
            throw new IllegalStateException("Funcionário é chefe de outros; remova ou reatribua subordinados antes de excluir.");
        }
        funcionarioRepo.delete(f);
    }

    public Page<Funcionario> findAll(Pageable p){
        return funcionarioRepo.findAll(p);
    }
    public Page<Funcionario> findByDepartamento(Long departamentoId, Pageable p){
        return funcionarioRepo.findByDepartamentoId(departamentoId, p);
    }
    public Page<Funcionario> findByCargo(Long cargoId, Pageable p){
        return funcionarioRepo.findByCargoId(cargoId, p);
    }
    public Page<Funcionario> findByChefe(Long chefeId, Pageable p){
        return funcionarioRepo.findByChefeId(chefeId, p);
    }
    public Optional<Funcionario> findById(Long id){
        return funcionarioRepo.findById(id);
    }
}
