package com.example.auction.dto;

import java.util.Date;

import com.example.auction.model.Auction;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
public class AuctionRequest{
    private String title;
    private String description;

    @NotNull
    @Positive
    private Double startingPrice; // not optional

    @NotNull
    private Long sellerId; // not optional

    @NotNull
    @Future
    private Date startTime; // not optional

    @NotNull
    @Future
    private Date endTime; // not optional

    public String getTitle(){ return title;}
    public void setTitle(String title){ this.title = title;}
    public String getDescription(){ return description;}
    public void setDescription(String description){ this.description = description;}
    public Double getStartingPrice(){ return startingPrice;}
    public void setStartingPrice(Double startingPrice){ this.startingPrice = startingPrice;}
    public Long getSellerId(){ return sellerId;}
    public void setSellerId(Long sellerId){ this.sellerId = sellerId;}
    public Date getStartTime(){ return startTime;}
    public void setStartTime(Date startTime){ this.startTime = startTime;}
    public Date getEndTime(){ return endTime;}
    public void setEndTime(Date endTime){ this.endTime = endTime;}

}
