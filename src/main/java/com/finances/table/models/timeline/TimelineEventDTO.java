package com.finances.table.models.timeline;

import com.finances.table.models.cellChange.CellDiffDTO;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record TimelineEventDTO(

        UUID userId,
        String userName,
        Instant timestamp,
        List<CellDiffDTO> changes
){
}
