package com.example.auction.model;

import java.util.Date;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "auctions")
@Data
public class Auction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private Double startingPrice;
    private Double currentPrice;
    private Long sellerId;
    private Date startTime;
    private Date endTime;

    //constructors, getters, setters
    public Auction() {}
    public Auction(String title, String description, Double startingPrice, Long sellerId, Date startTime, Date endTime) {
        this.title = title;
        this.description = description;
        this.startingPrice = startingPrice;
        this.currentPrice = startingPrice;
        this.sellerId = sellerId;
        this.startTime = startTime;
        this.endTime = endTime;
    }
}
