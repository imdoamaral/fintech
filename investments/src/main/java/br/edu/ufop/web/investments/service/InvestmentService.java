package br.edu.ufop.web.investments.service;

import br.edu.ufop.web.investments.converter.InvestmentConverter;
import br.edu.ufop.web.investments.domain.InvestmentDomain;
import br.edu.ufop.web.investments.domain.usecase.CreateInvestmentUseCase;
import br.edu.ufop.web.investments.dto.CreateInvestmentDTO;
import br.edu.ufop.web.investments.dto.InvestmentDTO;
import br.edu.ufop.web.investments.dto.InvestmentSummaryDTO;
import br.edu.ufop.web.investments.dto.UpdateInvestmentDTO;
import br.edu.ufop.web.investments.entity.InvestmentEntity;
import br.edu.ufop.web.investments.enums.EnumInvestmentType;
import br.edu.ufop.web.investments.exception.UseCaseException;
import br.edu.ufop.web.investments.repository.IInvestmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.EnumMap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InvestmentService {
    private final IInvestmentRepository repository;
    private final CreateInvestmentUseCase useCase;

    public InvestmentDTO create(CreateInvestmentDTO createInvestmentDTO) {
        InvestmentDomain investmentDomain = InvestmentConverter.toInvestmentDomain(createInvestmentDTO);

        useCase.setInvestmentDomain(investmentDomain);
        useCase.validate();

        InvestmentEntity saved = repository.save(InvestmentConverter.toInvestmentEntity(investmentDomain));

        return InvestmentConverter.toInvestmentDTO(saved);
    }

    public List<InvestmentDTO> getAll(Optional<EnumInvestmentType> typeOptional) {
        List<InvestmentEntity> entityList = typeOptional
                .map(repository::findAllByType)
                .orElseGet(repository::findAll);

        return entityList.stream()
                .map(InvestmentConverter::toInvestmentDTO)
                .toList();
    }

    public InvestmentDTO update(UUID id, UpdateInvestmentDTO updateInvestmentDTO) {
        Optional<InvestmentEntity> entityOptional = repository.findById(id);

        if (entityOptional.isEmpty()) {
            throw new UseCaseException("Investment ID was not found.");
        }

        InvestmentEntity entity = entityOptional.get();

        if (updateInvestmentDTO.getType() == null) {
            throw new UseCaseException("Investment type is required.");
        }

        if (updateInvestmentDTO.getSymbol() == null || updateInvestmentDTO.getSymbol().trim().isEmpty()) {
            throw new UseCaseException("Investment symbol is required.");
        }

        if (updateInvestmentDTO.getQuantity() == null || updateInvestmentDTO.getQuantity() <= 0) {
            throw new UseCaseException("Investment quantity must be greater than zero.");
        }

        if (updateInvestmentDTO.getPurchasePrice() == null || updateInvestmentDTO.getPurchasePrice() <= 0) {
            throw new UseCaseException("Purchase price must be greater than zero.");
        }

        if (updateInvestmentDTO.getPurchaseDate() == null) {
            throw new UseCaseException("Purchase date is required");
        }

        entity.setType(updateInvestmentDTO.getType());
        entity.setSymbol(updateInvestmentDTO.getSymbol());
        entity.setQuantity(updateInvestmentDTO.getQuantity());
        entity.setPurchasePrice(updateInvestmentDTO.getPurchasePrice());
        entity.setPurchaseDate(updateInvestmentDTO.getPurchaseDate());

        repository.save(entity);

        return InvestmentConverter.toInvestmentDTO(entity);
    }

    public void delete(UUID id) {
        Optional<InvestmentEntity> entityOptional = repository.findById(id);

        if (entityOptional.isEmpty()) {
            throw new UseCaseException("Investment ID was not found.");
        }

        repository.delete(entityOptional.get());
    }

    public InvestmentSummaryDTO getSummary() {
        List<InvestmentEntity> entityList = repository.findAll();

        float totalInvested = 0f;
        EnumMap<EnumInvestmentType, Float> totalByType = new EnumMap<>(EnumInvestmentType.class);

        for (InvestmentEntity entity : entityList) {
            float invested = entity.getPurchasePrice() * entity.getQuantity();
            totalInvested += invested;

            float currentByType = totalByType.getOrDefault(entity.getType(), 0f);
            totalByType.put(entity.getType(), currentByType + invested);
        }

        return InvestmentSummaryDTO.builder()
                .totalInvested(totalInvested)
                .totalByType(totalByType)
                .assetCount(entityList.size())
                .build();
    }
}
