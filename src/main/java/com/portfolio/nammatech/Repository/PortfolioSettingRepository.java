package com.portfolio.nammatech.Repository;

import com.portfolio.nammatech.Entity.PortfolioSetting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PortfolioSettingRepository extends JpaRepository<PortfolioSetting, Long> {

    Optional<PortfolioSetting> findByUserId(Long userId);

    boolean existsByUserId(Long userId);
}
