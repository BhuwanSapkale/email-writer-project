package com.email.writer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
//@Getter
//@Setter
//@AllArgsConstructor
public class EmailRequest {
    private String emailContent;
    private String tone;

}
