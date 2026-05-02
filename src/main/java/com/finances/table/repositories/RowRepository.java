package com.finances.table.repositories;

import com.finances.table.models.row.RowModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface RowRepository extends JpaRepository<RowModel, UUID> {

        List<RowModel> findByTableId(UUID tableId);
}
