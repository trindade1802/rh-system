package com.exemplo.rh.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "funcionarios",
       uniqueConstraints = {@UniqueConstraint(columnNames = {"cpf"}), @UniqueConstraint(columnNames = {"email"})})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString
public class Funcionario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nome;

    @Email @NotBlank
    private String email;

    @NotBlank
    @Column(nullable=false, length = 14)
    private String cpf;

    @PastOrPresent
    private LocalDate dataContratacao;

    @Positive
    private Double salario;

    @ManyToOne
    @JoinColumn(name = "departamento_id")
    private Departamento departamento;

    @ManyToOne
    @JoinColumn(name = "cargo_id")
    private Cargo cargo;

    @ManyToOne
    @JoinColumn(name = "chefe_id")
    private Funcionario chefe;
}
