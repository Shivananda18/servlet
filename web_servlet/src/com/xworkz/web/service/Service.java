package com.xworkz.web.service;

import com.xworkz.web.dto.ContactDto;
import com.xworkz.web.dto.CustomerFeedBackDto;

public interface Service {

    String SaveContacts(ContactDto contactDto);

    String saveFeedBack(CustomerFeedBackDto customerFeedBackDto);
}
