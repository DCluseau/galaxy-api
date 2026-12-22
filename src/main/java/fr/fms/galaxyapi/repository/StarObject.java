package fr.fms.galaxyapi.repository;

import org.hibernate.sql.ast.tree.expression.Star;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StarObject  extends JpaRepository<Star,Long> {
}
