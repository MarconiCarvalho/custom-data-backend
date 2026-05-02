package com.finances.table.models.cellChange;

public record UpdateCellRequest(

        String columnId,
        Object value
){
}
