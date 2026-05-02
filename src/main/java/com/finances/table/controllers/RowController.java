package com.finances.table.controllers;

import com.finances.table.models.cellChange.UpdateCellRequest;
import com.finances.table.models.timeline.TimelineEventDTO;
import com.finances.table.models.user.UserModel;
import com.finances.table.services.RowService;
import com.finances.table.services.TimelineService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/rows")
public class RowController {

        private final RowService rowService;
        private final TimelineService timelineService;

    public RowController(RowService rowService, TimelineService timelineService) {
        this.rowService = rowService;
        this.timelineService = timelineService;
    }

    @PatchMapping("/{rowId}/cell")
    public void updateCell(@PathVariable UUID rowId,
                           @RequestBody UpdateCellRequest request,
                           @AuthenticationPrincipal UserModel user){

            rowService.updateCell(
                    rowId,
                    request.columnId(),
                    request.value(),
                    user
            );
    }

    @GetMapping("/{rowId}/timeline")
    public List<TimelineEventDTO> getTimeline(@PathVariable UUID rowId){
        return timelineService.getTimeline(rowId);
    }
}
