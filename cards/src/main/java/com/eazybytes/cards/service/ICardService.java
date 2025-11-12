package com.eazybytes.cards.service;

import com.eazybytes.cards.dto.CardsDto;

public interface ICardService {

/**
 * @param - Input MobileNumber
 *
 */
  void createCard(String mobileNumber);

  /**
   *
   * @param - Input MobileNumber
   */
  CardsDto fetchCard(String mobileNumber);

  /**
   *
   * @param cardsDto - CardsDto Object
   * @return boolean indicating if the update of card details is successful or not
   */
  boolean updateCard(CardsDto cardsDto);

  /**
   *
   * @param mobileNumber - Input mobileNumber
   */
  boolean deleteCard(String mobileNumber);

}
