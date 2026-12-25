package com.xworkz.web.dao;

import com.xworkz.web.dto.ContactDto;
import com.xworkz.web.dto.CustomerFeedBackDto;

public interface Dao {

    String SaveContacts(ContactDto contactDto);

    String saveFeedBack(CustomerFeedBackDto customerFeedBackDto);
}
