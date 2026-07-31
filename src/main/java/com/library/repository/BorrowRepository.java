package com.library.repository;

import com.library.model.Borrow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface BorrowRepository extends JpaRepository<Borrow, Long> {
      List<Borrow> findByUserId(Long userId);
      Optional<Borrow> findByUserIdAndBookIdAndReturnDateIsNull(Long userId, Long bookId);
}
