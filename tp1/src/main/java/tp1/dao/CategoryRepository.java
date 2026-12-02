package tp1.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tp1.entities.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    // C'est vide aussi !
}