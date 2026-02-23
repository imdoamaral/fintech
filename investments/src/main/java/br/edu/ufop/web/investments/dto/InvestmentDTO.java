package br.edu.ufop.web.investments.dto;

import br.edu.ufop.web.investments.enums.EnumInvestmentType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvestmentDTO {
    private UUID id;
    private EnumInvestmentType type;
    private String symbol;
    private Integer quantity;
    private Float purchasePrice;
    private LocalDate purchaseDate;
}
