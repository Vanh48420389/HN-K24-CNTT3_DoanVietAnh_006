package org.example.hnk24cntt3_doanvietanh_006.repository;

import org.example.hnk24cntt3_doanvietanh_006.model.entity.Hotwheel;
import org.hibernate.query.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface HotwheelRepository extends JpaRepository<Hotwheel, Long> {
    List<Hotwheel> findByIsDeletedFalse();
    Optional<Hotwheel> findByIdAndIsDeletedFalse(Long id);

    @Query("SELECT h FROM Hotwheel h WHERE h.isDeleted = false AND " +
            "(LOWER(h.model) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(h.collection) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Hotwheel> searchByModelOrCollection(@Param("keyword") String keyword, Pageable pageable);
}
