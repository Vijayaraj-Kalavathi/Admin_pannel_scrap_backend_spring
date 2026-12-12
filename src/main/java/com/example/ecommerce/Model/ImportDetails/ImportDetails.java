package com.example.ecommerce.Model.ImportDetails;

import com.example.ecommerce.Model.Customer;
import com.example.ecommerce.Model.ScrapType;
import com.example.ecommerce.Model.User;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "importdetails")
public class ImportDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false)
    private User user;

    @Column(name = "date_date", nullable = false)
    private LocalDate dateDate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "scraptype_id", referencedColumnName = "id", nullable = false)
    private ScrapType scrapType;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "importer_id", referencedColumnName = "customer_id", nullable = true)
    private Customer importer;

    @Column(name = "third_party_exporter", nullable = true)
    private String thirdPartyExporter;

    @Column(name = "vehicle_no", nullable = true)
    private String vehicle_no;

    @Column(nullable = false, precision = 12, scale = 3)
    private BigDecimal weight;

    @Column(name = "per_kg_rate", nullable = false, precision = 12, scale = 2)
    private BigDecimal perKgRate;

    @Column(name = "net_weight_amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal netWeightAmount;

    @Column(name = "cgst_amount", precision = 12, scale = 2)
    private BigDecimal cgstAmount = BigDecimal.ZERO;

    @Column(name = "sgst_amount", precision = 12, scale = 2)
    private BigDecimal sgstAmount = BigDecimal.ZERO;

    @Column(name = "igst_amount", precision = 12, scale = 2)
    private BigDecimal igstAmount = BigDecimal.ZERO;

    public ImportDetails() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDate getDateDate() {
        return dateDate;
    }

    public void setDateDate(LocalDate dateDate) {
        this.dateDate = dateDate;
    }

    public ScrapType getScrapType() {
        return scrapType;
    }

    public void setScrapType(ScrapType scrapType) {
        this.scrapType = scrapType;
    }

    public Customer getImporter() {
        return importer;
    }

    public void setImporter(Customer importer) {
        this.importer = importer;
    }

    public String getThirdPartyExporter() {
        return thirdPartyExporter;
    }

    public void setThirdPartyExporter(String thirdPartyExporter) {
        this.thirdPartyExporter = thirdPartyExporter;
    }

    public String getVehicle_no() {
        return vehicle_no;
    }

    public void setVehicle_no(String vehicle_no) {
        this.vehicle_no = vehicle_no;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public BigDecimal getPerKgRate() {
        return perKgRate;
    }

    public void setPerKgRate(BigDecimal perKgRate) {
        this.perKgRate = perKgRate;
    }

    public BigDecimal getNetWeightAmount() {
        return netWeightAmount;
    }

    public void setNetWeightAmount(BigDecimal netWeightAmount) {
        this.netWeightAmount = netWeightAmount;
    }

    public BigDecimal getCgstAmount() {
        return cgstAmount;
    }

    public void setCgstAmount(BigDecimal cgstAmount) {
        this.cgstAmount = cgstAmount;
    }

    public BigDecimal getSgstAmount() {
        return sgstAmount;
    }

    public void setSgstAmount(BigDecimal sgstAmount) {
        this.sgstAmount = sgstAmount;
    }

    public BigDecimal getIgstAmount() {
        return igstAmount;
    }

    public void setIgstAmount(BigDecimal igstAmount) {
        this.igstAmount = igstAmount;
    }
}
