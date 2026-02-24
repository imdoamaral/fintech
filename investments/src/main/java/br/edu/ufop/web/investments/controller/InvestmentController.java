package br.edu.ufop.web.investments.controller;

import br.edu.ufop.web.investments.dto.CreateInvestmentDTO;
import br.edu.ufop.web.investments.dto.InvestmentDTO;
import br.edu.ufop.web.investments.dto.InvestmentSummaryDTO;
import br.edu.ufop.web.investments.dto.UpdateInvestmentDTO;
import br.edu.ufop.web.investments.enums.EnumInvestmentType;
import br.edu.ufop.web.investments.service.InvestmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/investments")
@RequiredArgsConstructor
public class InvestmentController {
    private final InvestmentService investmentService;

    @GetMapping("/status")
    public ResponseEntity<String> getStatus() {
        return ResponseEntity.ok("Investments service is running");
    }

    @PostMapping
    public ResponseEntity<InvestmentDTO> create(@RequestBody CreateInvestmentDTO createInvestmentDTO) {
        return ResponseEntity.ok(investmentService.create(createInvestmentDTO));
    }

    @GetMapping
    public ResponseEntity<List<InvestmentDTO>> getAll(@RequestParam(value = "type", required = false) EnumInvestmentType type) {
        return ResponseEntity.ok(investmentService.getAll(Optional.ofNullable(type)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InvestmentDTO> update(@PathVariable(value = "id") UUID id,
                                                @RequestBody UpdateInvestmentDTO updateInvestmentDTO) {
        return ResponseEntity.ok(investmentService.update(id, updateInvestmentDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable(value = "id") UUID id) {
        investmentService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/summary")
    public ResponseEntity<InvestmentSummaryDTO> getSummary() {
        return ResponseEntity.ok(investmentService.getSummary());
    }
}
