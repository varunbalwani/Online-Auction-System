package com.example.auction.dto;

import jakarta.validation.constraints.NotNull;


public class BidRequest {
    @NotNull
    private Long bidderId;

    @NotNull
    private Double amount;
    public Long getBidderId(){ return bidderId;}
    public void setBidderId(Long bidderId){ this.bidderId = bidderId;}
    public Double getAmount(){ return amount;}
    public void setAmount(Double amount){ this.amount = amount;}
}
