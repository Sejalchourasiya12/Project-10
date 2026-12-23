package com.rays.form;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

import com.rays.common.BaseForm;
import com.rays.dto.LibraryFineDTO;

public class LibraryFineForm extends BaseForm<LibraryFineDTO> {

    @NotEmpty(message = "Fine Code is Required")
    private String fineCode;

    @NotEmpty(message = "Member Name is Required")
    private String memberName;

    @NotEmpty(message = "Fine Amount is Required")
    @Pattern(regexp = "^[0-9]+(\\.[0-9]{1,2})?$", message = "Fine Amount must be a valid number")
    private String fineAmount;

    @NotEmpty(message = "Status is Required")
    private String status;

    public String getFineCode() { return fineCode; }
    public void setFineCode(String fineCode) { this.fineCode = fineCode; }

    public String getMemberName() { return memberName; }
    public void setMemberName(String memberName) { this.memberName = memberName; }

    public String getFineAmount() { return fineAmount; }
    public void setFineAmount(String fineAmount) { this.fineAmount = fineAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public LibraryFineDTO getDto() {
        LibraryFineDTO dto = initDTO(new LibraryFineDTO());
        dto.setFineCode(fineCode);
        dto.setMemberName(memberName);
        dto.setFineAmount(fineAmount);
        dto.setStatus(status);
        return dto;
    }
}