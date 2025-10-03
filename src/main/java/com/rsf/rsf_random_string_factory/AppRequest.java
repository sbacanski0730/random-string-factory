package com.rsf.rsf_random_string_factory;

import lombok.Data;

@Data
public class AppRequest {
    private String characters;
    private int min;
    private int max;
    private int combinations;
}
