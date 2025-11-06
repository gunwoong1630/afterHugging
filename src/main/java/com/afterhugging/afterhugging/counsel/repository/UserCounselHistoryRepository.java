package com.afterhugging.afterhugging.counsel.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import com.afterhugging.afterhugging.counsel.domain.UserCounselHistory;

public interface UserCounselHistoryRepository extends JpaRepository<UserCounselHistory, Long> {
	Optional<UserCounselHistory> findCounselHistoryByMemberId(@Param("memberId") Long memberId);
	void deleteByMemberId(Long memberId);
}