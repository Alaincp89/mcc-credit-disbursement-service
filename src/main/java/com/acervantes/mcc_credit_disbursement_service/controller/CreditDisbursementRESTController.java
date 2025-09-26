package com.acervantes.mcc_credit_disbursement_service.controller;

import com.acervantes.mcc_credit_disbursement_service.dto.CreditDisbursementDTO;
import com.acervantes.mcc_credit_disbursement_service.repository.ICreditDisbursementRepository;
import com.acervantes.mcc_credit_disbursement_service.service.interfaces.ICreditDisbursementService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/credit-disbursements")
@AllArgsConstructor
public class CreditDisbursementRESTController {

    private final ICreditDisbursementService creditDisbursementService;

    @GetMapping
    public List<CreditDisbursementDTO> getAllCreditDisbursement(){
        return this.creditDisbursementService.getAll();
    }

    @PostMapping
    public CreditDisbursementDTO addCreditDisbursement(@RequestBody CreditDisbursementDTO creditDisbursementDTO){
        return this.creditDisbursementService.add(creditDisbursementDTO);
    }

}
