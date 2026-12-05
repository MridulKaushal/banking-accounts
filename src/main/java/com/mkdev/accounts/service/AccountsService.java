package com.mkdev.accounts.service;

import com.mkdev.accounts.dto.CustomerDto;


public interface AccountsService {

    /**
     *
     * @param customerDto
     */
    void createAccount(CustomerDto customerDto);

    CustomerDto fetchAccount(String mobileNumber);

    void udpateAccount(CustomerDto customerDto);

    void deleteAccount(String mobileNumber);
}
