package com.austin.lazzy_api.entity.dto;

import java.time.LocalDateTime;

public record ClientDto (  String name,String product,LocalDateTime createdAt,String paymentMethod){
}
