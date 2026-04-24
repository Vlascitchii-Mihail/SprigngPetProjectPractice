package com.pet.learn_spring.infrastructure.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record RegistrationData(
        @JsonProperty("x") Date date,
        @JsonProperty("y") Integer count
) {
}
