package com.pragma.loan.application;

import com.pragma.loan.domain.Loan;
import com.pragma.loan.infrastructure.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanService {
    @Autowired
    private LoanRepository loanRepository;

    public Loan createLoan(Loan loan) {
        return loanRepository.save(loan);
    }

    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    public Loan getLoanById(Long id) {
        return loanRepository.findById(id).orElse(null);
    }

    public Loan updateLoan(Long id, Loan loan) {
        Loan existingLoan = loanRepository.findById(id).orElse(null);
        if (existingLoan!= null) {
            existingLoan.setClientName(loan.getClientName());
            existingLoan.setAmount(loan.getAmount());
            existingLoan.setStatus(loan.getStatus());
            return loanRepository.save(existingLoan);
        }
        return null;
    }

    public void deleteLoan(Long id) {
        loanRepository.deleteById(id);
    }
}