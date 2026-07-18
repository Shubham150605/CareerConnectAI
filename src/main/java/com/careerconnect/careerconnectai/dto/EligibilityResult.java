package com.careerconnect.careerconnectai.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class EligibilityResult {

    private boolean eligible;
    private List<String> reasons;
}