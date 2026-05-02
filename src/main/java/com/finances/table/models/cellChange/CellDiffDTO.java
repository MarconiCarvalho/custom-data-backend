package com.finances.table.models.cellChange;

public record CellDiffDTO(

        String columId,
        Object oldValue,
        Object newValue
){
}
