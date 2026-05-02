package com.finances.table.repositories;

import com.finances.table.models.cellChange.CellChange;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CellChangeRepository extends JpaRepository<CellChange, UUID> {

    List<CellChange> findByRowIdOrderByChangeAtDesc(UUID rowId);

    Optional<CellChange> findTopByRowIdOrderByChangeAtDesc(UUID rowId);

}
