package co.ao.sigp.catequese.domain.service;

import co.ao.sigp.catequese.domain.model.CatequeseCatequista;
import co.ao.sigp.catequese.domain.repository.CatequistaRepository;
import co.ao.sigp.catequese.domain.exception.BusinessException;
import co.ao.sigp.catequese.domain.exception.EntityNotFoundException;
import co.ao.sigp.catequese.domain.model.enums.EstadoDeRegisto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Period;
import java.util.Optional;
import java.util.Random;

@Service
@Transactional
@Slf4j
public class CatequistaService {
    
    @Autowired
    private CatequistaRepository repository;
    
    public CatequeseCatequista salvar(CatequeseCatequista catequista) {
        log.info("Salvando catequista: {}", catequista.getIdDadosPessoais() != null ? 
            catequista.getIdDadosPessoais().getNomeCompleto() : "Novo");
        
        if (catequista.isNovoRegisto()) {
            validarDuplicatas(catequista);
            catequista.prepararNovoRegisto();
            catequista.setCodigoCatequista(gerarCodigoUnico());
        } else {
            catequista.prepararEditarRegisto();
        }
        
        validarIdadeMinima(catequista);
        validarContactos(catequista);
        validarTipoCatequista(catequista);
        
        return repository.save(catequista);
    }
    
    @Transactional(readOnly = true)
    public Page<CatequeseCatequista> listarAtivos(Pageable pageable) {
        log.debug("Listando catequistas ativos - Página: {}", pageable.getPageNumber());
        return repository.findAllAtivos(pageable);
    }
    
    @Transactional(readOnly = true)
    public Page<CatequeseCatequista> listarPorTipo(String tipo, Pageable pageable) {
        log.debug("Listando catequistas por tipo: {}", tipo);
        return repository.findByTipoCatequista(tipo, pageable);
    }
    
    @Transactional(readOnly = true)
    public Optional<CatequeseCatequista> buscarPorId(Integer id) {
        log.debug("Buscando catequista por ID: {}", id);
        return repository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public Optional<CatequeseCatequista> buscarPorCodigo(String codigo) {
        log.debug("Buscando catequista por código: {}", codigo);
        return repository.findByCodigo(codigo);
    }
    
    public void remover(Integer id) {
        log.info("Removendo catequista ID: {}", id);
        CatequeseCatequista catequista = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Catequista não encontrado com ID: " + id));
        
        catequista.apagar(EstadoDeRegisto.APAGADO);
        repository.save(catequista);
    }
    
    public void recuperar(Integer id) {
        log.info("Recuperando catequista ID: {}", id);
        CatequeseCatequista catequista = buscarPorId(id)
            .orElseThrow(() -> new EntityNotFoundException("Catequista não encontrado com ID: " + id));
        
        catequista.recuperar();
        repository.save(catequista);
    }
    
    private String gerarCodigoUnico() {
        String codigo;
        do {
            codigo = "CTQ" + LocalDate.now().getYear() + 
                    String.format("%04d", new Random().nextInt(10000));
        } while (repository.findByCodigo(codigo).isPresent());
        
        log.debug("Código gerado: {}", codigo);
        return codigo;
    }
    
    private void validarDuplicatas(CatequeseCatequista catequista) {
        if (catequista.getIdDadosPessoais() == null) {
            throw new BusinessException("Dados pessoais obrigatórios");
        }
        
        var duplicatas = repository.findPossiveisDuplicatas(
            catequista.getIdDadosPessoais().getNomeCompleto(),
            catequista.getIdDadosPessoais().getDataNascimento()
        );
        
        if (!duplicatas.isEmpty()) {
            log.warn("Possível duplicata encontrada para: {}", 
                catequista.getIdDadosPessoais().getNomeCompleto());
            throw new BusinessException("Já existe um catequista com o mesmo nome e data de nascimento");
        }
    }
    
    private void validarIdadeMinima(CatequeseCatequista catequista) {
        if (catequista.getIdDadosPessoais() != null && 
            catequista.getIdDadosPessoais().getDataNascimento() != null) {
            
            LocalDate dataNascimento = catequista.getIdDadosPessoais().getDataNascimento();
            int idade = Period.between(dataNascimento, LocalDate.now()).getYears();
            
            if (idade < 18) {
                throw new BusinessException("Catequista deve ter no mínimo 18 anos");
            }
        }
    }
    
    private void validarContactos(CatequeseCatequista catequista) {
        if (catequista.getIdDadosPessoais() != null && 
            (catequista.getIdDadosPessoais().getContactos() == null || 
             catequista.getIdDadosPessoais().getContactos().isEmpty())) {
            throw new BusinessException("Catequista deve ter pelo menos um contacto");
        }
    }
    
    private void validarTipoCatequista(CatequeseCatequista catequista) {
        if (catequista.getTipoCatequista() == null || catequista.getTipoCatequista().trim().isEmpty()) {
            throw new BusinessException("Tipo de catequista é obrigatório (Residente ou Auxiliar)");
        }
        
        String tipo = catequista.getTipoCatequista().toUpperCase();
        if (!tipo.equals("RESIDENTE") && !tipo.equals("AUXILIAR")) {
            throw new BusinessException("Tipo de catequista deve ser RESIDENTE ou AUXILIAR");
        }
    }
}
