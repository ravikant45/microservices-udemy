package com.eazybytes.cards.service.impl;

import com.eazybytes.cards.constants.CardsConstants;
import com.eazybytes.cards.dto.CardsDto;
import com.eazybytes.cards.entity.Cards;
import com.eazybytes.cards.exception.CardAlreadyExistsException;
import com.eazybytes.cards.exception.ResourceNotFoundException;
import com.eazybytes.cards.mapper.CardsMapper;
import com.eazybytes.cards.repository.CardRepository;
import com.eazybytes.cards.service.ICardService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class CardServiceImpl implements ICardService {


    CardRepository cardRepository;
    /**
     * @param mobileNumber
     */
    @Override
    public void createCard(String mobileNumber) {
        Optional<Cards> cards=cardRepository.findByMobileNumber(mobileNumber);
        if(cards.isPresent()){
            throw new CardAlreadyExistsException("Card already registered with the given mobileNumber:"+mobileNumber);
        }
        cardRepository.save(createNewCard(mobileNumber));
    }

    public Cards createNewCard(String mobileNumber){
       Cards card=new Cards();
       long randomCardNumber=100000000000L+new Random().nextInt(900000000);
       card.setCardNumber(Long.toString(randomCardNumber));
       card.setCardType(CardsConstants.CREDIT_CARD);
       card.setMobileNumber(mobileNumber);
       card.setTotalLimit(CardsConstants.NEW_CARD_LIMIT);
       card.setAmountUsed(0);
       card.setAvailableAmount(CardsConstants.NEW_CARD_LIMIT);
       return card;
    }

    /**
     * @param mobileNumber
     */
    @Override
    public CardsDto fetchCard(String mobileNumber) {
        Cards cards=cardRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()-> new ResourceNotFoundException("Card","Mobile Number",mobileNumber)
        );
       return CardsMapper.matToCardsDto(cards,new CardsDto());
    }

    /**
     * @param cardsDto - CardsDto Object
     * @return boolean indicating if the update of card details is successful or not
     */
    @Override
    public boolean updateCard(CardsDto cardsDto) {
        Cards cards=cardRepository.findByCardNumber(cardsDto.getCardNumber()).orElseThrow(
                ()->new ResourceNotFoundException("Card","Card Number",cardsDto.getCardNumber())
        );
        CardsMapper.mapToCards(cardsDto,cards);
        cardRepository.save(cards);
        return true;
    }

    /**
     * @param mobileNumber - Input mobileNumber
     */
    @Override
    public boolean deleteCard(String mobileNumber) {
        Cards cards=cardRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()-> new ResourceNotFoundException("Card","Mobile Number",mobileNumber)
        );
        cardRepository.deleteById(cards.getCardId());
        return true;
    }


}
