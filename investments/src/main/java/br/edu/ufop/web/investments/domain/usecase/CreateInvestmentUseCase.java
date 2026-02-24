package br.edu.ufop.web.investments.domain.usecase;

import br.edu.ufop.web.investments.domain.InvestmentDomain;
import br.edu.ufop.web.investments.exception.UseCaseException;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Component
public class CreateInvestmentUseCase {
    @Setter
    private InvestmentDomain investmentDomain;

    public void validate() {
        if (investmentDomain == null) {
            throw new UseCaseException("Investment payload is required.");
        }

        if (investmentDomain.getType() == null) {
            throw new UseCaseException("Investment type is required.");
        }

        if (investmentDomain.getSymbol() == null || investmentDomain.getSymbol().trim().isEmpty()) {
            throw new UseCaseException("Investment symbol is required.");
        }

        if (investmentDomain.getPurchasePrice() == null || investmentDomain.getPurchasePrice() <= 0) {
            throw new UseCaseException("Purchase price must be greater than zero.");
        }

        if (investmentDomain.getPurchaseDate() == null) {
            throw new UseCaseException("Purchase date is required.");
        }
    }
}
