package com.spring.ai.firstproject.firstproject.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
public class Tut {
    private String title;
    private String content;
    private String createdYear;
}
