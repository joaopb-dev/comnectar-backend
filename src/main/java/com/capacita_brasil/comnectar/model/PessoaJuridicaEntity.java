package com.capacita_brasil.comnectar.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.DiscriminatorValue;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
// REMOVA ESTA LINHA: @Table(name = "pessoa_juridica") -> Não precisa mais, herda de 'pessoa'
@DiscriminatorValue("PJ") // Opcional: Se quiser que no banco apareça "PJ" na coluna de tipo
public class PessoaJuridicaEntity extends PessoaEntity {

    // O banco precisa aceitar NULL (para quando for PF), mas o validador Java garante que PJ tenha CNPJ
    @Column(nullable = true, unique = true, length = 14)
    private String cnpj;

    @Column(name = "nome_fantasia", nullable = true, length = 255)
    private String nomeFantasia;
}