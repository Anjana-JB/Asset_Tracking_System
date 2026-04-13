package com.demo.asset.tracking.system.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "asset")
public class Asset {

@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer id;

private String name;
    private String type;
    private String status;
   
    @Column(nullable = false)
    private Boolean isDeleted = false;
}
