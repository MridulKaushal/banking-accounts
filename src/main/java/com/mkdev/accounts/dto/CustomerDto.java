package com.mkdev.accounts.dto;



import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(
        name = "Customer",
        description = "Schema to hold Customer and Account Information"
)
public class CustomerDto {

    @NotEmpty(message = "Name cannot be empty or null")
    @Size(min=5, max=30,message = "The length of customer name should be between 5 and 30")
    @Schema(
            description = "Name of the Customer",
            example = "Sam Wilkins"
    )
    private String name;

    @NotEmpty(message = "Email cannot be empty or null")
    @Email(message = "Email address should be valid")
    @Schema(
            description = "Email of the Customer",
            example = "sam.wilkings@gmail.com"
    )
    private String email;

    @Pattern(regexp = "^[0-9]{10}$",message = "Mobile number must be 10 digits")
    @Schema(
            description = "Mobile number of the Customer",
            example = "1234567899"
    )
    private String mobileNumber;

    @Schema(
            description = "Account details of the customer"
    )
    private AccountsDto accountsDto;
}
