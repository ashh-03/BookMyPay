package org.bookmypay.userservice.repository;

import org.bookmypay.userservice.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository< Role ,Long> {

    Optional<Role> findByName(String name);
}
