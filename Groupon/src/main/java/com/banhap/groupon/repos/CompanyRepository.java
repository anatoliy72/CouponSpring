package com.banhap.groupon.repos;

import com.banhap.groupon.beans.Client.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Integer> {

    Optional<Company> findByName(String name);

    boolean existsByEmail(String email);
    boolean existsByPassword (String password);
    boolean existsByName(String name);
    boolean existsByIdAndName(int companyId, String companyName);
    boolean existsByEmailAndPassword(String email, String password);



}
