package com.rays.dto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.rays.common.BaseDTO;

@Entity
@Table(name = "ST_LIBRARY_FINE")
public class LibraryFineDTO extends BaseDTO {

    @Column(name = "FINE_CODE", length = 50)
    private String fineCode;

    @Column(name = "MEMBER_NAME", length = 50)
    private String memberName;

    @Column(name = "FINE_AMOUNT", length = 50)
    private String fineAmount;

    @Column(name = "STATUS", length = 50)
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
    public String getValue() { return memberName; }

    @Override
    public String getUniqueKey() { return "fineCode"; }

    @Override
    public String getUniqueValue() { return fineCode; }

    @Override
    public String getLabel() { return "Fine Code"; }

    @Override
    public String getTableName() { return "LibraryFine"; }
}