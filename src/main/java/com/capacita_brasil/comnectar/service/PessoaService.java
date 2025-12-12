package com.capacita_brasil.comnectar.service;

import com.capacita_brasil.comnectar.dto.PessoaFisicaDTO;
import com.capacita_brasil.comnectar.dto.PessoaJuridicaDTO;
import com.capacita_brasil.comnectar.model.PessoaEntity;
import com.capacita_brasil.comnectar.model.PessoaJuridicaEntity;
import com.capacita_brasil.comnectar.repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PessoaService {

    @Autowired
    private PessoaRepository repository;

    /**
     * CADASTRO DE PESSOA JURÍDICA (POST)
     * Recebe o DTO blindado, limpa máscaras e salva na tabela filha.
     */
    @Transactional
    public PessoaJuridicaEntity cadastrarPJ(PessoaJuridicaDTO dto) {
        // 1. Instancia a Entidade Específica (Tabela Filha)
        PessoaJuridicaEntity entity = new PessoaJuridicaEntity();

        // 2. Mapeia campos exclusivos de PJ
        entity.setNomeFantasia(dto.nomeFantasia());
        entity.setCnpj(limpar(dto.cnpj()));

        // 3. Mapeia campos herdados (Tabela Pai)
        // Regra de Negócio: Na PJ, o "Nome" da tabela pai é o do Representante
        entity.setNome(dto.nomeRepresentante());
        entity.setCpf(limpar(dto.cpfRepresentante())); // CPF do Representante

        // 4. Mapeia Endereço e Contato (Comuns)
        preencherDadosComuns(entity, dto.estado(), dto.municipio(), dto.endereco(),
                dto.email(), dto.whatsapp(), dto.website());

        // 5. Salva (O @PrePersist vai gerar o Hash baseado no CNPJ)
        return repository.save(entity);
    }

    /**
     * ATUALIZAR PESSOA JURÍDICA (PUT)
     * Regra: Atualiza dados cadastrais, mas blinda CNPJ e CPF para não quebrar o Hash ID.
     */
    @Transactional
    public PessoaJuridicaEntity atualizarPJ(String idHash, PessoaJuridicaDTO dto) {
        // 1. Busca a empresa pelo Hash (Se não achar, lança erro)
        PessoaJuridicaEntity entity = (PessoaJuridicaEntity) repository.findById(idHash)
                .orElseThrow(() -> new RuntimeException("Empresa não encontrada para o ID informado."));

        // 2. Validação de Segurança:
        // Verifica se o usuário está tentando mudar o CNPJ (o que mudaria o ID)
        String cnpjLimpo = limpar(dto.cnpj());
        if (!entity.getCnpj().equals(cnpjLimpo)) {
            throw new RuntimeException("Não é permitido alterar o CNPJ de um cadastro existente, pois ele define a identidade do registro.");
        }

        // 3. Atualiza os dados permitidos
        entity.setNomeFantasia(dto.nomeFantasia());

        // Atualiza Representante (Tabela Pai)
        entity.setNome(dto.nomeRepresentante());

        // Atualiza Endereço e Contato
        preencherDadosComuns(entity, dto.estado(), dto.municipio(), dto.endereco(),
                dto.email(), dto.whatsapp(), dto.website());

        // 4. Salva as alterações
        return repository.save(entity);
    }

    // --- ATUALIZAR PESSOA FÍSICA (PUT) ---
    @Transactional
    public PessoaEntity atualizarPF(String idHash, PessoaFisicaDTO dto) {
        // 1. Busca a pessoa pelo ID
        PessoaEntity entity = repository.findById(idHash)
                .orElseThrow(() -> new RuntimeException("Pessoa não encontrada."));

        // 2. Trava de Segurança: Não permite mudar o CPF (pois é a identidade)
        String cpfLimpo = limpar(dto.cpf());
        if (!entity.getCpf().equals(cpfLimpo)) {
            throw new RuntimeException("Não é permitido alterar o CPF.");
        }

        // 3. Atualiza dados pessoais
        entity.setNome(dto.nome());

        // 4. Atualiza contatos e endereço (Reaproveitando seu método auxiliar)
        preencherDadosComuns(entity, dto.estado(), dto.municipio(), dto.endereco(),
                dto.email(), dto.whatsapp(), dto.website());

        return repository.save(entity);
    }

    /**
     * CADASTRO DE PESSOA FÍSICA (POST)
     * Recebe o DTO blindado e salva na tabela pai.
     */
    @Transactional
    public PessoaEntity cadastrarPF(PessoaFisicaDTO dto) {
        // 1. Instancia a Entidade Base (Tabela Pai)
        PessoaEntity entity = new PessoaEntity();

        // 2. Mapeia campos Pessoais
        entity.setNome(dto.nome());
        entity.setCpf(limpar(dto.cpf())); // CPF do próprio indivíduo

        // 3. Mapeia Endereço e Contato
        preencherDadosComuns(entity, dto.estado(), dto.municipio(), dto.endereco(),
                dto.email(), dto.whatsapp(), dto.website());

        // 4. Salva (O @PrePersist vai gerar o Hash baseado no CPF)
        return repository.save(entity);
    }

    // --- MÉTODOS AUXILIARES (ADICIONADOS) ---

    private void preencherDadosComuns(PessoaEntity entity, String uf, String mun,
                                      String end, String mail, String zap, String site) {
        entity.setEstado(uf);
        entity.setMunicipio(mun);
        entity.setEndereco(end);
        entity.setEmail(mail);
        entity.setWebsite(site);

        // Limpa máscara do WhatsApp antes de salvar (se existir)
        entity.setWhatsapp(limpar(zap));
    }

    // Remove tudo que não é número (para CPF, CNPJ e Telefone)
    // Ex: "111.222-33" vira "11122233"
    private String limpar(String valor) {
        if (valor == null) return null;
        return valor.replaceAll("\\D", "");
    }
}