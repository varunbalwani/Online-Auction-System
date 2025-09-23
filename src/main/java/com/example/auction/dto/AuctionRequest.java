package com.example.auction.dto;

import java.util.Date;

import com.example.auction.model.Auction;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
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

}
