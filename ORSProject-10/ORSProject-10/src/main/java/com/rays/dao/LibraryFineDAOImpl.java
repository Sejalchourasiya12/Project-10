package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.stereotype.Repository;

import com.rays.common.BaseDAOImpl;
import com.rays.common.UserContext;
import com.rays.dto.LibraryFineDTO;

@Repository
public class LibraryFineDAOImpl extends BaseDAOImpl<LibraryFineDTO> implements LibraryFineDAOInt {

    @Override
    public Class<LibraryFineDTO> getDTOClass() {
        return LibraryFineDTO.class;
    }

    @Override
    public List<Predicate> getWhereClause(LibraryFineDTO dto, CriteriaBuilder cb, Root<LibraryFineDTO> qRoot) {

        List<Predicate> conditions = new ArrayList<Predicate>();

        if (!isEmptyString(dto.getFineCode())) {
            conditions.add(cb.like(qRoot.get("fineCode"), dto.getFineCode() + "%"));
        }
        if (!isEmptyString(dto.getMemberName())) {
            conditions.add(cb.like(qRoot.get("memberName"), dto.getMemberName() + "%"));
        }
        if (!isEmptyString(dto.getFineAmount())) {
            conditions.add(cb.equal(qRoot.get("fineAmount"), dto.getFineAmount()));
        }
        if (!isEmptyString(dto.getStatus())) {
            conditions.add(cb.like(qRoot.get("status"), dto.getStatus()));
        }
        return conditions;
    }

    @Override
    protected void populate(LibraryFineDTO dto, UserContext userContext) {
        // No derived fields for this entity
    }
}