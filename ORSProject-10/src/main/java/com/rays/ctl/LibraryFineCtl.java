package com.rays.ctl;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rays.common.BaseCtl;
import com.rays.dto.LibraryFineDTO;
import com.rays.form.LibraryFineForm;
import com.rays.service.LibraryFineServiceInt;

/**
 * REST controller for managing Library Fine operations in the ORS application.
 * Extends {@link BaseCtl} to inherit common CRUD and search endpoints.
 * All endpoints are accessible under the {@code /LibraryFine} base URL mapping.
 *
 * @author Sejal
 */
@RestController
@RequestMapping(value = "LibraryFine")
public class LibraryFineCtl extends BaseCtl<LibraryFineDTO, LibraryFineServiceInt, LibraryFineForm> {

}