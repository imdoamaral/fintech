package br.edu.ufop.web.investments.converter;

import br.edu.ufop.web.investments.domain.InvestmentDomain;
import br.edu.ufop.web.investments.dto.CreateInvestmentDTO;
import br.edu.ufop.web.investments.dto.InvestmentDTO;
import br.edu.ufop.web.investments.entity.InvestmentEntity;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class InvestmentConverter {
    public static InvestmentDomain toInvestmentDomain(CreateInvestmentDTO createInvestmentDTO) {
        return InvestmentDomain.builder()
                .type(createInvestmentDTO.getType())
                .symbol(createInvestmentDTO.getSymbol())
                .quantity(createInvestmentDTO.getQuantity())
                .purchasePrice(createInvestmentDTO.getPurchasePrice())
                .purchaseDate(createInvestmentDTO.getPurchaseDate())
                .build();
    }

    public static InvestmentEntity toInvestmentEntity(InvestmentDomain investmentDomain) {
        return InvestmentEntity.builder()
                .type(investmentDomain.getType())
                .symbol(investmentDomain.getSymbol())
                .quantity(investmentDomain.getQuantity())
                .purchasePrice(investmentDomain.getPurchasePrice())
                .purchaseDate(investmentDomain.getPurchaseDate())
                .build();
    }

    public static InvestmentDTO toInvestmentDTO(InvestmentEntity investmentEntity) {
        return InvestmentDTO.builder()
                .id(investmentEntity.getId())
                .type(investmentEntity.getType())
                .symbol(investmentEntity.getSymbol())
                .quantity(investmentEntity.getQuantity())
                .purchasePrice(investmentEntity.getPurchasePrice())
                .purchaseDate(investmentEntity.getPurchaseDate())
                .build();
    }
}
