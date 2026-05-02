package com.finances.table.services;
import com.finances.table.models.cellChange.CellChange;
import com.finances.table.models.cellChange.CellDiffDTO;
import com.finances.table.models.timeline.TimelineEventDTO;
import com.finances.table.repositories.CellChangeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TimelineService {

    private final CellChangeRepository repository;

    public List<TimelineEventDTO> getTimeline(UUID rowId) {

        List<CellChange> changes =
                repository.findByRowIdOrderByChangeAtDesc(rowId);

        List<TimelineEventDTO> timeline = new ArrayList<>();
        List<CellChange> buffer = new ArrayList<>();

        for (CellChange c : changes) {

            if (buffer.isEmpty()) {
                buffer.add(c);
                continue;
            }

            CellChange last = buffer.get(buffer.size() -1);

            boolean sameUser =
                    last.getUser().getId().equals(c.getUser().getId());


            boolean closeTime =
                    Duration.between(c.getChangeAt(), last.getChangeAt())
                            .toSeconds() < 5;

            if (sameUser && closeTime){
                buffer.add(c);
            } else {
                timeline.add(mapEvent(buffer));
                buffer.clear();
                buffer.add(c);
            }
        }
            if (!buffer.isEmpty()){
                timeline.add(mapEvent(buffer));
            }
            return timeline;
    }
    private TimelineEventDTO mapEvent(List<CellChange> changes){

        CellChange first = changes.get(0);

        return new TimelineEventDTO(
            first.getUser().getId(),
            first.getUser().getName(),
            first.getChangeAt(),
            changes.stream()
                    .map(c -> new CellDiffDTO(
                            c.getColumId(),
                            c.getOldValue(),
                            c.getNewValue()
                    ))
                    .toList()
        );
    }
}