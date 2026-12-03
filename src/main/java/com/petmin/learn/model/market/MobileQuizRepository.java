package com.petmin.learn.model.market;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MobileQuizRepository extends JpaRepository<MobileQuiz,String>{
 List<MobileQuiz> findByUidAndClosedFalseOrderByCreatedAtAsc(String uid);
 Optional<MobileQuiz> findByIdAndUid(String id,String uid);
}
