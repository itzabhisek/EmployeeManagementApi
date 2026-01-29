package com.apiexample_sep.dto;

import lombok.Data;

import java.util.Date;

@Data
public class ErrorDto {

    private Date date;
    private String message;
    private String url;
    public ErrorDto(Date date, String message, String url){
        this.date=date;
        this.message=message;
        this.url=url;
    }

}
