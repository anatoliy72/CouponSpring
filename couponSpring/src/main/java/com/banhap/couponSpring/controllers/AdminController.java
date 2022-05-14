package com.banhap.couponSpring.controllers;

import com.banhap.couponSpring.model.Company;
import com.banhap.couponSpring.exception.ErrMessage;
import com.banhap.couponSpring.exception.CouponGenerateException;
import com.banhap.couponSpring.services.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/company/")
    @ResponseStatus(HttpStatus.OK)
    public List<Company> getCompanies() throws CouponGenerateException {
        return adminService.getAllCompanies();
    }

    @GetMapping("/company/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Company getCompany(@PathVariable(name = "id") int companyId) throws CouponGenerateException {
        return adminService.getCompany(companyId).orElseThrow(()-> new CouponGenerateException(ErrMessage.ID_NOT_FOUND));
    }

    @PostMapping("/company/add")
    @ResponseStatus(HttpStatus.CREATED)
    public void addCompany(@RequestBody Company company) throws CouponGenerateException {
        adminService.addCompany(company);
    }

    @PutMapping("/company/update")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateCompany(@RequestBody Company company) throws CouponGenerateException {
        adminService.updateCompany(company);
    }

    @DeleteMapping("/company/delete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCompany(@RequestParam(name = "company") int companyId) throws CouponGenerateException {
        adminService.deleteCompany(companyId);
    }

}
