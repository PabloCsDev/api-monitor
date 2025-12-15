package com.pablo.apimonitor.repository;

import com.pablo.apimonitor.domain.ApiStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApiStatusRepository extends JpaRepository<ApiStatus, Long> {
}
