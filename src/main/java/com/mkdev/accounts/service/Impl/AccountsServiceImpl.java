package com.mkdev.accounts.service.Impl;

import com.mkdev.accounts.constants.AccountsConstants;
import com.mkdev.accounts.dto.AccountsDto;
import com.mkdev.accounts.dto.CustomerDto;
import com.mkdev.accounts.entity.Accounts;
import com.mkdev.accounts.entity.Customer;
import com.mkdev.accounts.exception.CustomerAlreadyExistsException;
import com.mkdev.accounts.exception.IncompleteDetailsException;
import com.mkdev.accounts.exception.ResourceNotFoundException;
import com.mkdev.accounts.mapper.AccountsMapper;
import com.mkdev.accounts.mapper.CustomerMapper;
import com.mkdev.accounts.repository.AccountsRepository;
import com.mkdev.accounts.repository.CustomerRepository;
import com.mkdev.accounts.service.AccountsService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountsServiceImpl implements AccountsService {

    private AccountsRepository accountsRepository;
    private CustomerRepository customerRepository;

    @Override
    public void createAccount(CustomerDto customerDto) {
        Customer customer = CustomerMapper.mapToCustomer(customerDto);
        Optional<Customer> optionalCustomer = customerRepository.findByMobileNumber(customer.getMobileNumber());
        if(optionalCustomer.isPresent()){
            throw new CustomerAlreadyExistsException("Customer already registered" +
                    "with the given mobileNumber");
        }


        Customer savedCustomer = customerRepository.save(customer);
        accountsRepository.save(createNewAccount(savedCustomer));
    }


    private Accounts createNewAccount(Customer customer){
        Accounts newAccount = new Accounts();
        newAccount.setCustomerId(customer.getCustomerId());
        long randomAccNumber = 1000000000L + new Random().nextInt(900000000);

        newAccount.setAccountNumber(randomAccNumber);
        newAccount.setAccountType(AccountsConstants.SAVINGS);
        newAccount.setBranchAddress(AccountsConstants.ADDRESS);
        return newAccount;
    }

    @Override
    public CustomerDto fetchAccount(String mobileNumber) {

        Customer customer = customerRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(
                        () -> new ResourceNotFoundException("Customer","mobileNumber",mobileNumber)
                );

        Accounts accounts = accountsRepository.findByCustomerId(customer.getCustomerId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Account","CustomerId",customer.getCustomerId().toString())
                );
        CustomerDto customerDto = CustomerMapper.mapToCustomerDto(customer);
        customerDto.setAccountsDto(AccountsMapper.mapToAccountsDto(accounts));

        return customerDto;
    }

    @Override
    @Transactional
    public void udpateAccount(CustomerDto customerDto) {

        AccountsDto accountsDto = customerDto.getAccountsDto();

        if(accountsDto == null) {
            throw new IncompleteDetailsException("Account details are required");
        }
        Accounts accounts = accountsRepository.findById(accountsDto.getAccountNumber())
                .orElseThrow(  
                        () -> new ResourceNotFoundException("Account", "AccountNumber",
                                accountsDto.getAccountNumber().toString())
                );
        AccountsMapper.updateAccounts(accountsDto, accounts);
        accountsRepository.save(accounts);

        Customer customer = customerRepository.findById(accounts.getCustomerId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Customer", "customerId",
                                customerDto.getMobileNumber())
                );
        CustomerMapper.updateCustomer(customerDto,customer);
        customerRepository.save(customer);


    }

    @Override
    public void deleteAccount(String mobileNumber) {

        Customer customer = customerRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Customer","mobileNumber",mobileNumber));

        accountsRepository.deleteByCustomerId(customer.getCustomerId());
        customerRepository.deleteById(customer.getCustomerId());
    }


}
