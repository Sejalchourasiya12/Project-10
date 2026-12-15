package com.rays.service;

import com.rays.common.BaseServiceInt;
import com.rays.common.UserContext;
import com.rays.dto.LibraryFineDTO;

public interface LibraryFineServiceInt extends BaseServiceInt<LibraryFineDTO> {

    LibraryFineDTO findByFineCode(String fineCode, UserContext userContext);
}