package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UtilizadorDTO {
    
    private Integer id;
    private String username;
    private String nome;
    private String email;
    private String perfil;
    private String status; // ATIVO, BLOQUEADO, INATIVO
    private Boolean ativo;
    private String observacoes;
}
