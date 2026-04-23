package com.counselor.qualify.repository;

import com.counselor.qualify.entity.CounselorProfile;
import com.counselor.qualify.entity.VerificationStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CounselorProfileRepository
        extends JpaRepository<CounselorProfile, Long>, JpaSpecificationExecutor<CounselorProfile> {

    Optional<CounselorProfile> findByUser_Id(Long userId);

    boolean existsByCertificateNo(String certificateNo);

    boolean existsByCertificateNoAndUser_IdNot(String certificateNo, Long userId);

    List<CounselorProfile> findByVerificationStatusOrderByIdDesc(VerificationStatus verificationStatus);
}
