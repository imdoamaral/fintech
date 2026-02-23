package br.edu.ufop.web.investments.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum EnumInvestmentType {
    ACAO(1, "Ações da bolsa"),
    CRIPTO(2, "Criptomoedas"),
    FUNDO(3, "Fundo de Investimento"),
    RENDA_FIXA(4, "Títulos de renda fixa"),
    OUTRO(5, "Outros");

    private Integer id;
    private String description;
}
