package com.appsdeveloperblog.ws.products.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GlobalException extends Exception{

    private Date timestamp;
    private String message;
}
