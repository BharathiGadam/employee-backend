package com.demo.employeemanagemnet.util;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseModel<T> {
    private String statusCode;
    private String message;
    private T data;
    private Long totalCount;
    private Integer pageNumber;
    private Integer pageSize;
    private String sortedBy;
}
