package com.finances.table.models.row;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "table_rows")
@Getter
@Setter
public class RowModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID Id;

    private UUID tableId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object>data;

    private Integer version;

}
