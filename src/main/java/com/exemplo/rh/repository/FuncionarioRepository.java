package com.exemplo.rh.repository;

import com.exemplo.rh.model.Funcionario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
    Optional<Funcionario> findByCpf(String cpf);
    Optional<Funcionario> findByEmail(String email);

    Page<Funcionario> findByDepartamentoId(Long departamentoId, Pageable p);
    Page<Funcionario> findByCargoId(Long cargoId, Pageable p);
    Page<Funcionario> findByChefeId(Long chefeId, Pageable p);

    Page<Funcionario> findByNomeContainingIgnoreCase(String nome, Pageable p);

    boolean existsByChefeId(Long chefeId);
}
