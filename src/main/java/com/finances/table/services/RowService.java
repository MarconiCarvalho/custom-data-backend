package com.finances.table.services;

import com.finances.table.models.cellChange.CellChange;
import com.finances.table.models.row.RowModel;
import com.finances.table.models.user.UserModel;
import com.finances.table.repositories.CellChangeRepository;
import com.finances.table.repositories.RowRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RowService {

    private final RowRepository rowRepository;
    private final CellChangeRepository cellChangeRepository;

    public void updateCell(UUID rowId,
                           String columId,
                           Object value,
                           UserModel user){
        RowModel row = rowRepository.findById(rowId)
                .orElseThrow(() -> new RuntimeException("Row not found"));

        Object oldValue = row.getData().get(columId);

        if(Objects.equals(oldValue, value)) return;

        row.getData().put(columId, value);
        row.setVersion(
                (row.getVersion() == null ? 0 : row.getVersion()) + 1
        );

        rowRepository.save(row);

        CellChange change = new CellChange();
        change.setRowId(rowId);
        change.setColumId(columId);
        change.setUser((UserModel) user);
        change.setChangeAt(Instant.now());
        change.setOldValue(oldValue);
        change.setNewValue(value);

        cellChangeRepository.save(change);
    }
}
