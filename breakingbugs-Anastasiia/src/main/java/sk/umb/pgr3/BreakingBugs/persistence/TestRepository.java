package sk.umb.pgr3.BreakingBugs.persistence;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface TestRepository extends CrudRepository<TestEntity, Long> {
    List<TestEntity> findByNazov (String nazov);
    List<TestEntity> deleteByNazov (String nazov);
}
