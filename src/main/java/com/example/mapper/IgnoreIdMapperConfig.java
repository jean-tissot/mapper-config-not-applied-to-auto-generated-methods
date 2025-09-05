package com.example.mapper;

import org.mapstruct.Condition;
import org.mapstruct.TargetPropertyName;

public class IgnoreIdMapperConfig {

    @Condition
    @SuppressWarnings("unused")
    public boolean isTargetFieldNotId(Long value, @TargetPropertyName String targetFieldName) {
        return !"id".equals(targetFieldName);
    }
}
