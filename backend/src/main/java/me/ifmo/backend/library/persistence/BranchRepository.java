package me.ifmo.backend.library.persistence;

import me.ifmo.backend.library.domain.Branch;
import me.ifmo.backend.library.domain.enums.BranchStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface BranchRepository extends JpaRepository<Branch, Long> {

    @Query(value = """
            SELECT branch.* FROM branches branch
            JOIN libraries library ON library.id = branch.library_id
            WHERE branch.id = :id AND branch.status = 'ACTIVE' AND library.status = 'ACTIVE'
            FOR SHARE OF branch, library
            """, nativeQuery = true)
    Optional<Branch> findActiveForCirculation(@Param("id") Long id);

    Page<Branch> findByLibrary_Id(Long libraryId, Pageable pageable);

    Page<Branch> findByStatus(BranchStatus status, Pageable pageable);

    Page<Branch> findByLibrary_IdAndStatus(Long libraryId, BranchStatus status, Pageable pageable);

    boolean existsByLibrary_IdAndStatusNot(Long libraryId, BranchStatus status);

    boolean existsByLibrary_IdAndNameIgnoreCase(Long libraryId, String name);
}
