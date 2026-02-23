package br.edu.ufop.web.investments.dto;

import br.edu.ufop.web.investments.enums.EnumInvestmentType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateInvestmentDTO {
    private EnumInvestmentType type;
    private String symbol;
    private Integer quantity;
    private Float purchasePrice;
    private LocalDate purchaseDate;
}
