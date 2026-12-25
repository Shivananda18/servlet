package com.xworkz.web.service.impl;

import com.xworkz.web.dao.Dao;
import com.xworkz.web.dao.DaoImpl;
import com.xworkz.web.dto.ContactDto;
import com.xworkz.web.dto.CustomerFeedBackDto;
import com.xworkz.web.service.Service;

public class ServiceImpl implements Service {
    Dao dao = new DaoImpl();

    @Override
    public String SaveContacts(ContactDto contactDto) {

        boolean firstName = false;
        boolean lastName = false;
        boolean age = false;
        boolean dob = false;
        boolean email = false;
        boolean address = false;
        boolean city = false;
        boolean gender = false;
        boolean county = false;
        boolean comments = false;
        boolean bloodGroup = false;
        boolean occupation = false;
        boolean pinCode = false;
        boolean qualification = false;
        boolean mobileNumber = false;
        boolean file = false;
        boolean state = false;


        if (contactDto.getFirstName() != null && !contactDto.getFirstName().isEmpty()) {
            firstName = true;
        }
        if (contactDto.getLastName() != null && !contactDto.getLastName().isEmpty()) {
            lastName = true;
        }
        if (contactDto.getState() != null && !contactDto.getState().isEmpty()) {
            state = true;
        }
        if (contactDto.getAge() > 0) {
            age = true;
        }
        if (contactDto.getDob() != null && !contactDto.getDob().isEmpty()) {
            dob = true;
        }
        if (contactDto.getEmail() != null && !contactDto.getEmail().isEmpty()) {
            email = true;
        }
        if (contactDto.getAddress() != null && !contactDto.getAddress().isEmpty()) {
            address = true;
        }
        if (contactDto.getCity() != null && !contactDto.getCity().isEmpty()) {
            city = true;
        }
        if (contactDto.getCountry() != null && !contactDto.getCountry().isEmpty()) {
            county = true;
        }
        if (contactDto.getGender() != '\u0000' && contactDto.getGender() != ' ') {
            gender = true;
        }
        if (contactDto.getComments() != null && !contactDto.getComments().isEmpty()) {
            comments = true;
        }
        if (contactDto.getBloodGroup() != null && !contactDto.getBloodGroup().isEmpty()) {
            bloodGroup = true;
        }
        if (contactDto.getOccupation() != null && !contactDto.getOccupation().isEmpty()) {
            occupation = true;
        }
        if (contactDto.getPinCode() > 0) {
            pinCode = true;
        }
        if (contactDto.getQualification() != null && !contactDto.getQualification().isEmpty()) {
            qualification = true;
        }
        if (contactDto.getMobileNumber() > 0) {
            mobileNumber = true;
        }
        if (contactDto.getFile() != null && !contactDto.getFile().isEmpty()) {
            file = true;
        }
        if (state && file && mobileNumber && qualification && pinCode && occupation && bloodGroup && comments && gender && county && city && address && email && dob && age && lastName && firstName) {

            return dao.SaveContacts(contactDto);
        } else {
            return "enter valid input";
        }
    }

    @Override
    public String saveFeedBack(CustomerFeedBackDto customerFeedBackDto) {
        boolean fullName = false;
        boolean email = false;
        boolean likes = false;
        boolean rating = false;
        boolean comments = false;
        boolean suggestions = false;
        boolean age = false;
        boolean city = false;
        boolean file = false;
        boolean orderId = false;
        boolean isBuyAgain = false;
        boolean isRecommended = false;
        boolean getFavoriteFeature = false;
        boolean productName = false;
        boolean phoneNumber = false;
        boolean visitDate = false;


        if (customerFeedBackDto.getFullName() != null && !customerFeedBackDto.getFullName().isEmpty()) {
            fullName = true;
        }
        if (customerFeedBackDto.getEmail() != null && !customerFeedBackDto.getEmail().isEmpty()) {
            email = true;
        }
        if (customerFeedBackDto.getLikes() != null) {
            likes = true;
        }
        if (customerFeedBackDto.getRating() > 0) {
            rating = true;
        }
        if (customerFeedBackDto.getComments() != null && !customerFeedBackDto.getComments().isEmpty()) {
            comments = true;
        }
        if (customerFeedBackDto.getSuggestions() != null && !customerFeedBackDto.getSuggestions().isEmpty()) {
            suggestions = true;
        }
        if (customerFeedBackDto.getAge() > 0) {
            age = true;
        }
        if (customerFeedBackDto.getCity() != null && !customerFeedBackDto.getCity().isEmpty()) {
            city = true;
        }
        if (customerFeedBackDto.getFile() != null && !customerFeedBackDto.getFile().isEmpty()) {
            file = true;
        }
        if (customerFeedBackDto.isBuyAgain()) {
            isBuyAgain = true;
        }
        if (customerFeedBackDto.isRecommended()) {
            isRecommended = true;
        }
        if (customerFeedBackDto.getFavoriteFeature() != null && !customerFeedBackDto.getFavoriteFeature().isEmpty()) {
            getFavoriteFeature = true;
        }
        if (customerFeedBackDto.getProductName() != null && !customerFeedBackDto.getProductName().isEmpty()) {
            productName = true;
        }
        if (customerFeedBackDto.getOrderId() > 0) {
            orderId = true;
        }
        if (customerFeedBackDto.getPhoneNumber() > 0) {
            phoneNumber = true;
            if (customerFeedBackDto.getVisitDate() != null && !customerFeedBackDto.getVisitDate().isEmpty()) {
                visitDate = true;
            }
            if (visitDate && phoneNumber && orderId && productName && getFavoriteFeature && isRecommended && isBuyAgain && comments && file && city && age && suggestions && rating && likes && email && fullName)
                return dao.saveFeedBack(customerFeedBackDto);
        }
        return "invalid user data...";
    }

}
