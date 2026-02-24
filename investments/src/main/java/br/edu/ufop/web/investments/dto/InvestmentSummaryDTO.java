package br.edu.ufop.web.investments.dto;

import br.edu.ufop.web.investments.enums.EnumInvestmentType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvestmentSummaryDTO {
    private Float totalInvested;
    private Map<EnumInvestmentType, Float> totalByType;
    private int assetCount;
}
