package com.capacita_brasil.comnectar.repository;

import com.capacita_brasil.comnectar.model.PessoaEntity;
import com.capacita_brasil.comnectar.model.PessoaJuridicaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PessoaRepository extends JpaRepository<PessoaEntity, String> {

    // 1. Busca Genérica (Procura qualquer Pessoa, Física ou Jurídica, pelo CPF/CNPJ)
    // O Spring gera o SQL: SELECT * FROM pessoa WHERE cpf = ?
    Optional<PessoaEntity> findByCpf(String cpf);

    // 2. Validação Rápida (Retorna true/false)
    // Útil para impedir cadastros duplicados antes de tentar salvar
    boolean existsByCpf(String cpf);

    // 3. A BUSCA "INTELIGENTE" (Lista empresas pelo CPF do dono)
    // Aqui usamos JPQL (Java Persistence Query Language) para filtrar apenas objetos PJ
    @Query("SELECT pj FROM PessoaJuridicaEntity pj WHERE pj.cpf = :cpfDono")
    List<PessoaJuridicaEntity> findEmpresasByDono(@Param("cpfDono") String cpfDono);
}