package com.mkdev.accounts.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(
        name = "Accounts",
        description = "Schema to hold Account Information"
)
public class AccountsDto {

    @Pattern(regexp = "(^\\\\d{10}$)",message = "Account number must be 10 digits")
    @NotEmpty(message = "Account Number cannot be null")
    @Schema(
            description = "Account number of MK Bank Account",
            example = "1234567899"
    )
    private Long accountNumber;

    @Schema(
            description = "Account Type of MK Bank",
            example = "Savings"
    )
    @NotEmpty(message = "Account Type cannot be null or empty")
    private String accountType;

    @Schema(
            description = "MK Bank Branch Address",
            example = "123 Delhi"
    )
    @NotEmpty(message = "Branch Address cannot be null or empty")
    private String branchAddress;

}
