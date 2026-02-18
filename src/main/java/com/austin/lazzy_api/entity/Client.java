package com.austin.lazzy_api.entity;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
@Data
@Getter
@Setter
public class Client {

    private Long id;

    private String name;

    private String product;

    private LocalDateTime createdAt;

    private String paymentMethod;
}
