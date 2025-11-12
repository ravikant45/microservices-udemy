package com.eazybytes.loans.repository;

import com.eazybytes.loans.entity.Loans;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoansRepository extends JpaRepository<Loans,Long> {
    /**
     *
     * @param mobileNumber - Input mobile Number
     */
    Optional<Loans> findByMobileNumber(String mobileNumber);
    /**
     *
     * @param loanNumber - Input loan Number
     */
    Optional<Loans> findByLoanNumber(String loanNumber);
}
