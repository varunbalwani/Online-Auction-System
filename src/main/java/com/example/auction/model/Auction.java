package com.example.auction.model;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "auctions")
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
    public Long getId(){ return id;}
    public void setId(Long id){ this.id = id;}
    public String getTitle(){ return title;}
    public void setTitle(String title){ this.title = title;}
    public String getDescription(){ return description;}
    public void setDescription(String description){ this.description = description;}
    public Double getStartingPrice(){ return startingPrice;}
    public void setStartingPrice(Double startingPrice){ this.startingPrice = startingPrice;}
    public Double getCurrentPrice(){ return currentPrice;}
    public void setCurrentPrice(Double currentPrice){ this.currentPrice = currentPrice;}
    public Long getSellerId(){ return sellerId;}
    public void setSellerId(Long sellerId){ this.sellerId = sellerId;}
    public Date getStartTime(){ return startTime;}
    public void setStartTime(Date startTime){ this.startTime = startTime;}
    public Date getEndTime(){ return endTime;}
    public void setEndTime(Date endTime){ this.endTime = endTime;}
}
