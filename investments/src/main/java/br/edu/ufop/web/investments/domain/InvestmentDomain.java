package br.edu.ufop.web.investments.domain;

import br.edu.ufop.web.investments.enums.EnumInvestmentType;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvestmentDomain {
    private EnumInvestmentType type;
    private String symbol;
    private Integer quantity;
    private Float purchasePrice;
    private LocalDate purchaseDate;
}
