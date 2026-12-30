
package com.rahul.medicare.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rahul.medicare.entity.User;

// User entity साठी database operations हाताळणारे Repository
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Email वापरून user शोधतो.
    // Optional म्हणजे user सापडला नाही तरी null return करण्याऐवजी
    // रिकामे Optional मिळते.
    Optional<User> findByEmail(String email);

    // दिलेला email database मध्ये आधीपासून आहे का ते तपासतो.
    boolean existsByEmail(String email);
}
