package com.SpringSecurity.spring_security_client.Repository;

import com.SpringSecurity.spring_security_client.entity.VerificationToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VerificationTokenREpo extends JpaRepository<VerificationToken, Long> {
}
