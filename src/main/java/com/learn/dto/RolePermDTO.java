package com.learn.dto;

import lombok.Data;

import java.util.List;

@Data
public class RolePermDTO {
    private Long roleId;
    private List<Long> permIds;
}