package com.afterhugging.afterhugging.counsel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.afterhugging.afterhugging.counsel.domain.UserHistory;

public interface UserHistoryRepository extends JpaRepository<UserHistory, Long> {
}