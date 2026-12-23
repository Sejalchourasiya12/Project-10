package com.rays.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rays.common.BaseServiceImpl;
import com.rays.common.UserContext;
import com.rays.dao.LibraryFineDAOInt;
import com.rays.dto.LibraryFineDTO;

@Service
@Transactional
public class LibraryFineServiceImpl extends BaseServiceImpl<LibraryFineDTO, LibraryFineDAOInt>
        implements LibraryFineServiceInt {

    @Override
    @Transactional(readOnly = true)
    public LibraryFineDTO findByFineCode(String fineCode, UserContext userContext) {
        return dao.findByUniqueKey("fineCode", fineCode, userContext);
    }
}