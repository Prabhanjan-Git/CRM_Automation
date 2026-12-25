package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OmOrderRecord {

    private Long id;
    private String orderId;
    private String externalReferenceId;
    private LocalDateTime createdDate;
    private LocalDateTime submittedDate;
    private LocalDateTime createdOn;
    private String createdBy;
    private LocalDateTime updatedOn;
    private String updatedBy;
    private String status;
    private String statusReason;
    private String msisdn;
    private String channelId;
    private String circleName;
    private String orderReason;
    private String orderCategory;
    private String correlationId;
    private String interactionId;
    private Integer retryCount;
    private BigDecimal orderTotal;
    private LocalDateTime completionDate;

    public Long getId() {
        return id;
    }

    public void setId(
            Long id) {

        this.id = id;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(
            String orderId) {

        this.orderId = orderId;
    }

    public String getExternalReferenceId() {
        return externalReferenceId;
    }

    public void setExternalReferenceId(
            String externalReferenceId) {

        this.externalReferenceId =
                externalReferenceId;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(
            LocalDateTime createdDate) {

        this.createdDate = createdDate;
    }

    public LocalDateTime getSubmittedDate() {
        return submittedDate;
    }

    public void setSubmittedDate(
            LocalDateTime submittedDate) {

        this.submittedDate = submittedDate;
    }

    public LocalDateTime getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(
            LocalDateTime createdOn) {

        this.createdOn = createdOn;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(
            String createdBy) {

        this.createdBy = createdBy;
    }

    public LocalDateTime getUpdatedOn() {
        return updatedOn;
    }

    public void setUpdatedOn(
            LocalDateTime updatedOn) {

        this.updatedOn = updatedOn;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(
            String updatedBy) {

        this.updatedBy = updatedBy;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(
            String status) {

        this.status = status;
    }

    public String getStatusReason() {
        return statusReason;
    }

    public void setStatusReason(
            String statusReason) {

        this.statusReason = statusReason;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(
            String msisdn) {

        this.msisdn = msisdn;
    }

    public String getChannelId() {
        return channelId;
    }

    public void setChannelId(
            String channelId) {

        this.channelId = channelId;
    }

    public String getCircleName() {
        return circleName;
    }

    public void setCircleName(
            String circleName) {

        this.circleName = circleName;
    }

    public String getOrderReason() {
        return orderReason;
    }

    public void setOrderReason(
            String orderReason) {

        this.orderReason = orderReason;
    }

    public String getOrderCategory() {
        return orderCategory;
    }

    public void setOrderCategory(
            String orderCategory) {

        this.orderCategory = orderCategory;
    }

    public String getCorrelationId() {
        return correlationId;
    }

    public void setCorrelationId(
            String correlationId) {

        this.correlationId = correlationId;
    }

    public String getInteractionId() {
        return interactionId;
    }

    public void setInteractionId(
            String interactionId) {

        this.interactionId = interactionId;
    }

    public Integer getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(
            Integer retryCount) {

        this.retryCount = retryCount;
    }

    public BigDecimal getOrderTotal() {
        return orderTotal;
    }

    public void setOrderTotal(
            BigDecimal orderTotal) {

        this.orderTotal = orderTotal;
    }

    public LocalDateTime getCompletionDate() {
        return completionDate;
    }

    public void setCompletionDate(
            LocalDateTime completionDate) {

        this.completionDate =
                completionDate;
    }
}
