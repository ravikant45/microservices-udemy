package com.eazybytes.cards.repository;

import com.eazybytes.cards.dto.CardsDto;
import com.eazybytes.cards.entity.Cards;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CardRepository extends JpaRepository<Cards,Long> {
    /**
     *
     *
     * @param mobileNumber
     * @return cards data retrieved by mobile number
     */
    Optional<Cards> findByMobileNumber(String mobileNumber);

    /**
     *
     * @param cardsNumber - CardsDto Object
     *
     */
    Optional<Cards> findByCardNumber(String cardsNumber);
}
