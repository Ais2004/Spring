package com.backnd.backnd.repository;

import com.backnd.backnd.entity.PSX_PROFILES;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface PSXProfilesRepository extends JpaRepository<PSX_PROFILES, Long> {

	@Query(value = "SELECT * FROM PSX_PROFILES " +
            "WHERE CAST(SUBSTRING(METATABLE_CSV, 5, LOCATE(',', METATABLE_CSV) - 5) AS INT) = ?1",
    nativeQuery = true)
List<PSX_PROFILES> findByRuleNumber(int ruleNumber);

}
