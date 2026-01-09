package com.innoventes.test.app.dto;

import com.sun.istack.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Column;
import javax.validation.constraints.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class CompanyDTO {

	private Long id;

    @NotBlank(message = "Company name is mandatory")
    @Size(min = 5, message = "company name must be at least 5 character")
	private String companyName;

    @NotBlank(message = "email is mandatory")
    @Email(message = "Invalid Email Format")
	private String email;

    @PositiveOrZero(message = "Strength must be zero or a positive number")
	private Integer strength;
	
	private String webSiteURL;
    @Pattern(
            regexp = "^[A-za-z]{2}[0-9] {2}[Enen]{1}$",
            message = "company code must be in format: AA12E or AA12N"
    )
    @Size(max = 5, message = "length should be 5 character")
    @Column(name = "company_Code", unique = true)
    private String companyCode;
}
