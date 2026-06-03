package com.pragma.loan.application;

import com.pragma.loan.domain.Loan;
import com.pragma.loan.infrastructure.LoanRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LoanServiceTest {

    @Mock
    private LoanRepository loanRepository;

    @InjectMocks
    private LoanService loanService;

    @Test
    public void testCreateLoan() {
        Loan loan = new Loan("John Doe", 1000.0, "Pending");
        when(loanRepository.save(loan)).thenReturn(loan);
        Loan createdLoan = loanService.createLoan(loan);
        assertNotNull(createdLoan);
        assertEquals(loan.getClientName(), createdLoan.getClientName());
    }

    @Test
    public void testGetAllLoans() {
        Loan loan = new Loan("John Doe", 1000.0, "Pending");
        when(loanRepository.findAll()).thenReturn(List.of(loan));
        List<Loan> loans = loanService.getAllLoans();
        assertNotNull(loans);
        assertEquals(1, loans.size());
    }

    @Test
    public void testGetLoanById() {
        Loan loan = new Loan("John Doe", 1000.0, "Pending");
        when(loanRepository.findById(1L)).thenReturn(java.util.Optional.of(loan));
        Loan foundLoan = loanService.getLoanById(1L);
        assertNotNull(foundLoan);
        assertEquals(loan.getClientName(), foundLoan.getClientName());
    }

    @Test
    public void testUpdateLoan() {
        Loan loan = new Loan("John Doe", 1000.0, "Pending");
        when(loanRepository.findById(1L)).thenReturn(java.util.Optional.of(loan));
        loan.setClientName("Jane Doe");
        when(loanRepository.save(loan)).thenReturn(loan);
        Loan updatedLoan = loanService.updateLoan(1L, loan);
        assertNotNull(updatedLoan);
        assertEquals("Jane Doe", updatedLoan.getClientName());
    }

    @Test
    public void testDeleteLoan() {
        doNothing().when(loanRepository).deleteById(1L);
        loanService.deleteLoan(1L);
        verify(loanRepository, times(1)).deleteById(1L);
    }
}