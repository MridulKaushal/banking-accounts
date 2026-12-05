package com.mkdev.accounts.mapper;


import com.mkdev.accounts.dto.AccountsDto;
import com.mkdev.accounts.entity.Accounts;

public class AccountsMapper {


    public static AccountsDto mapToAccountsDto(Accounts accounts){
        AccountsDto accountsDto = new AccountsDto();
        accountsDto.setAccountNumber(accounts.getAccountNumber());
        accountsDto.setAccountType(accounts.getAccountType());
        accountsDto.setBranchAddress(accounts.getBranchAddress());
        return accountsDto;
    }

    public static Accounts mapToAccounts(AccountsDto accountsDto){
        Accounts accounts = new Accounts();
        accounts.setAccountNumber(accountsDto.getAccountNumber());
        accounts.setAccountType(accountsDto.getAccountType());
        accounts.setBranchAddress(accounts.getBranchAddress());
        return accounts;
    }

    public static Accounts updateAccounts(AccountsDto accountsDto,Accounts accounts){

        accounts.setAccountType(accountsDto.getAccountType());
        accounts.setBranchAddress(accounts.getBranchAddress());
        return accounts;
    }
}
